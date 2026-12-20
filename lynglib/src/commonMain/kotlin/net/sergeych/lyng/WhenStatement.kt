/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

sealed class WhenCondition(open val expr: Statement, open val pos: Pos) {
    protected fun bytecodeOnly(scope: Scope): Nothing {
        return scope.raiseIllegalState("bytecode-only execution is required; when condition needs compiled bytecode")
    }

    abstract suspend fun matches(scope: Scope, value: Obj): Boolean
}

class WhenEqualsCondition(
    override val expr: Statement,
    override val pos: Pos,
) : WhenCondition(expr, pos) {
    override suspend fun matches(scope: Scope, value: Obj): Boolean {
        return bytecodeOnly(scope)
    }
}

class WhenInCondition(
    override val expr: Statement,
    val negated: Boolean,
    override val pos: Pos,
) : WhenCondition(expr, pos) {
    override suspend fun matches(scope: Scope, value: Obj): Boolean {
        return bytecodeOnly(scope)
    }
}

class WhenIsCondition(
    override val expr: Statement,
    val negated: Boolean,
    override val pos: Pos,
) : WhenCondition(expr, pos) {
    override suspend fun matches(scope: Scope, value: Obj): Boolean {
        return bytecodeOnly(scope)
    }
}

class WhenNullableCondition(
    val negated: Boolean,
    override val pos: Pos,
) : WhenCondition(ExpressionStatement(net.sergeych.lyng.obj.ConstRef(net.sergeych.lyng.obj.ObjVoid.asReadonly), pos), pos) {
    override suspend fun matches(scope: Scope, value: Obj): Boolean {
        return bytecodeOnly(scope)
    }
}

data class WhenCase(val conditions: List<WhenCondition>, val block: Statement)

class WhenStatement(
    val value: Statement,
    val cases: List<WhenCase>,
    val elseCase: Statement?,
    override val pos: Pos,
) : Statement() {
    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "when statement")
    }
}
