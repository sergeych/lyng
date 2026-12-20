/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.tools

import net.sergeych.lyng.ModuleScope
import net.sergeych.lyng.Pos
import net.sergeych.lyng.Scope
import net.sergeych.lyng.Script
import net.sergeych.lyng.pacman.ImportProvider

/**
 * Import provider for IDE background features that never throws on missing modules.
 * It allows all imports and returns an empty [ModuleScope] for unknown packages so
 * the compiler can still build MiniAst for Quick Docs / highlighting.
 */
class IdeLenientImportProvider private constructor(root: Scope) : ImportProvider(root) {
    override suspend fun createModuleScope(pos: Pos, packageName: String): ModuleScope {
        return try {
            Script.defaultImportManager.createModuleScope(pos, packageName)
        } catch (_: Throwable) {
            ModuleScope(this, pos, packageName)
        }
    }

    companion object {
        /** Create a provider based on the default manager's root scope. */
        fun create(): IdeLenientImportProvider = IdeLenientImportProvider(Script.defaultImportManager.rootScope)
    }
}
