/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.bytecode.BytecodeStatement
import net.sergeych.lyng.bytecode.CmdVm
import net.sergeych.lyng.bytecode.seedFrameLocalsFromScope
import net.sergeych.lyng.obj.Obj

internal suspend fun executeBytecodeWithSeed(scope: Scope, stmt: Statement, label: String): Obj {
    val bytecode = when (stmt) {
        is BytecodeStatement -> stmt
        is BytecodeBodyProvider -> stmt.bytecodeBody()
        else -> null
    } ?: scope.raiseIllegalState("$label requires bytecode statement")
    scope.pos = bytecode.pos
    bytecode.callOnFast(scope)?.let { return it }
    return CmdVm().execute(bytecode.bytecodeFunction(), scope, scope.args) { frame, _ ->
        seedFrameLocalsFromScope(frame, scope)
    }
}
