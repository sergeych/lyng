/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.pacman

import net.sergeych.lyng.*
import net.sergeych.mptools.CachedExpression

/**
 * Package manager INTERFACE (abstract class). Performs import routines
 * using abstract [createModuleScope] method ot be implemented by heirs.
 *
 * Notice that [createModuleScope] is responsible for caching the modules;
 * base class relies on caching. This is not implemented here as the correct
 * caching strategy depends on the import provider
 */
abstract class ImportProvider(
    val rootScope: Scope,
    val securityManager: SecurityManager = SecurityManager.allowAll
) {

    open fun getActualProvider() = this

    /**
     * Find an import and create a scope for it. This method must implement caching so repeated
     * imports are not repeatedly loaded and parsed and should be cheap.
     *
     * @throws ImportException if the module is not found
     */
    abstract suspend fun createModuleScope(pos: Pos,packageName: String): ModuleScope

    /**
     * Check that the import is possible and allowed. This method is called on compile time by [Compiler];
     * actual module loading is performed by [ModuleScope.importInto]
     */
    suspend fun prepareImport(pos: Pos, name: String, symbols: Map<String, String>?): ModuleScope {
        if (!securityManager.canImportModule(name))
            throw ImportException(pos, "Module $name is not allowed")
        symbols?.keys?.forEach {
            if (!securityManager.canImportSymbol(name, it)) throw ImportException(
                pos,
                "Symbol $name.$it is not allowed"
            )
        }
        return createModuleScope(pos, name)
    }

    fun newModule() = newModuleAt(Pos.builtIn)

    fun newModuleAt(pos: Pos): ModuleScope =
        ModuleScope(this, pos, "unknown")

    private data class StdScopeSeed(
        val stdlib: ModuleScope,
        val plan: Map<String, Int>
    )

    private var cachedStdScopeSeed = CachedExpression<StdScopeSeed>()

    suspend fun newStdScope(pos: Pos = Pos.builtIn): ModuleScope {
        val seed = cachedStdScopeSeed.get {
            val stdlib = prepareImport(pos, "lyng.stdlib", null)
            val plan = LinkedHashMap<String, Int>()
            for ((name, record) in stdlib.objects) {
                if (!record.visibility.isPublic) continue
                plan[name] = plan.size
            }
            StdScopeSeed(stdlib, plan)
        }
        val module = newModuleAt(pos)
        if (seed.plan.isNotEmpty()) module.applySlotPlan(seed.plan)
        seed.stdlib.importInto(module, null)
        // Predeclare regex match result slot ($~) in every module scope.
        module.addOrUpdateItem("$~", net.sergeych.lyng.obj.ObjNull)
        return module
    }
}
