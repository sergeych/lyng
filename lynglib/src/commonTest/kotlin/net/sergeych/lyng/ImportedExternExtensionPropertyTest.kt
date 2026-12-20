/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.bridge.globalBinder
import net.sergeych.lyng.obj.ObjClass
import net.sergeych.lyng.obj.ObjString
import kotlin.test.Test
import kotlin.test.assertEquals

class ImportedExternExtensionPropertyTest {
    @Test
    fun importedExtensionGetterCanCallExternFromItsImportedRuntimeModule() = runTest {
        val imports = Script.defaultImportManager.copy()
        imports.addPackage("test.contract.runtime") { module ->
            module.eval(
                """
                package test.contract.runtime

                class ContractContext(val label: String)
                class ContractRegistryBase
                class ContractRegistry : ContractRegistryBase

                extern val Contracts: ContractRegistry
                extern fun contractHandle(nameOrId: String): ContractContext
                """.trimIndent()
            )

            val contextClass = module.resolve(
                requireNotNull(module["ContractContext"]),
                "ContractContext"
            ) as ObjClass
            val registryClass = module.resolve(
                requireNotNull(module["ContractRegistry"]),
                "ContractRegistry"
            ) as ObjClass
            val context = contextClass.callOn(
                module.createChildScope(args = Arguments(ObjString("bound")))
            )
            val registry = registryClass.callOn(module.createChildScope())
            module.globalBinder().bindGlobalVarRaw("Contracts", get = { registry })
            module.globalBinder().bindGlobalFunRaw("contractHandle") { _, args ->
                assertEquals("Alpha", (args.firstAndOnly() as ObjString).value)
                context
            }
        }
        imports.addTextPackages(
            """
            package test.contract.Alpha
            import test.contract.runtime

            class AlphaContractAbi(val target: ContractContext)

            val ContractRegistryBase.AlphaHandle: ContractContext
                get() = contractHandle("Alpha")

            val ContractRegistryBase.Alpha: AlphaContractAbi
                get() = AlphaContractAbi(contractHandle("Alpha"))
            """.trimIndent()
        )

        val scope = imports.newStdScope()
        val handleResult = scope.eval(
            """
            import test.contract.runtime
            import test.contract.Alpha

            Contracts.AlphaHandle.label
            """.trimIndent()
        ) as ObjString
        assertEquals("bound", handleResult.value)

        val result = scope.eval(
            """
            import test.contract.runtime
            import test.contract.Alpha

            Contracts.Alpha.target.label
            """.trimIndent()
        ) as ObjString

        assertEquals("bound", result.value)
    }
}
