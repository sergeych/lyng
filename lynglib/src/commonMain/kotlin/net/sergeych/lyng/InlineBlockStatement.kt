/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj
import net.sergeych.lyng.obj.ObjVoid

class InlineBlockStatement(
    private val statements: List<Statement>,
    private val startPos: Pos,
) : Statement() {
    override val pos: Pos = startPos

    override suspend fun execute(scope: Scope): Obj {
        var last: Obj = ObjVoid
        for (stmt in statements) {
            last = requireBytecodeBody(scope, stmt, "inline block").execute(scope)
        }
        return last
    }

    fun statements(): List<Statement> = statements

    private suspend fun requireBytecodeBody(scope: Scope, stmt: Statement, label: String): net.sergeych.lyng.bytecode.BytecodeStatement {
        val bytecode = when (stmt) {
            is net.sergeych.lyng.bytecode.BytecodeStatement -> stmt
            is BytecodeBodyProvider -> stmt.bytecodeBody()
            else -> null
        }
        return bytecode ?: scope.raiseIllegalState("$label requires bytecode statement")
    }
}
