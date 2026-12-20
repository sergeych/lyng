/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.ListLiteralRef
import net.sergeych.lyng.obj.Obj

class DestructuringVarDeclStatement(
    val pattern: ListLiteralRef,
    val names: List<String>,
    val initializer: Statement,
    val isMutable: Boolean,
    val visibility: Visibility,
    val isTransient: Boolean,
    override val pos: Pos,
) : Statement() {
    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "destructuring declaration")
    }
}
