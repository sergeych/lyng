/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.FrameSlotRef
import net.sergeych.lyng.Pos
import net.sergeych.lyng.Scope
import net.sergeych.lyng.bytecode.*
import kotlin.test.Test
import kotlin.test.assertNull

class SeedLocalsRegressionTest {

    @Test
    fun seedFrameLocalsSkipsSelfReferentialFrameSlotRef() = runTest {
        val fn = CmdFunction(
            name = "seed-self-ref",
            localCount = 1,
            addrCount = 0,
            returnLabels = emptySet(),
            scopeSlotCount = 1,
            scopeSlotIndices = intArrayOf(0),
            scopeSlotNames = arrayOf(null),
            scopeSlotIsModule = booleanArrayOf(false),
            scopeSlotRequiresPreparedBinding = booleanArrayOf(false),
            scopeSlotRefPos = arrayOfNulls(1),
            localSlotNames = arrayOf("x"),
            localSlotMutables = booleanArrayOf(true),
            localSlotDelegated = booleanArrayOf(false),
            localSlotCaptures = booleanArrayOf(false),
            constants = listOf(BytecodeConst.IntVal(0)),
            cmds = emptyArray(),
            posByIp = emptyArray()
        )
        val scope = Scope(null, pos = Pos.builtIn)
        val record = scope.addConst("x", net.sergeych.lyng.obj.ObjInt.of(1))
        val frame = CmdFrame(CmdVm(), fn, scope, emptyList())
        record.value = FrameSlotRef(frame.frame, 0)
        scope.updateSlotFor("x", record)

        seedFrameLocalsFromScope(frame, scope)

        assertNull(frame.frame.getRawObj(0))
    }
}
