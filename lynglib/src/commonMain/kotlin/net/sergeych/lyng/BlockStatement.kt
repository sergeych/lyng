/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

class BlockStatement(
    val block: Script,
    val slotPlan: Map<String, Int>,
    val scopeId: Int,
    val captureSlots: List<CaptureSlot> = emptyList(),
    private val startPos: Pos,
) : Statement() {
    override val pos: Pos = startPos

    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "block statement")
    }

    fun statements(): List<Statement> = block.debugStatements()

}
