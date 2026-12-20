/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj
import net.sergeych.lyng.obj.ObjClass
import net.sergeych.lyng.obj.ObjException

class TryStatement(
    val body: Statement,
    val catches: List<CatchBlock>,
    val finallyClause: Statement?,
    private val startPos: Pos,
) : Statement() {
    override val pos: Pos = startPos

    data class CatchBlock(
        val catchVarName: String,
        val catchVarPos: Pos,
        val classNames: List<String>,
        val block: Statement
    )

    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "try statement")
    }

    private fun resolveExceptionClass(scope: Scope, name: String): ObjClass {
        val rec = scope[name]
        val cls = rec?.value as? ObjClass
        if (cls != null) return cls
        if (name == "Exception") return ObjException.Root
        scope.raiseSymbolNotFound("error class does not exist or is not a class: $name")
    }
}
