/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

class EnumDeclStatement(
    val declaredName: String,
    val qualifiedName: String,
    val entries: List<String>,
    val lifted: Boolean,
    private val startPos: Pos,
) : Statement() {
    override val pos: Pos = startPos

    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "enum declaration")
    }

    override suspend fun callOn(scope: Scope): Obj {
        val target = scope.parent ?: scope
        return execute(target)
    }
}
