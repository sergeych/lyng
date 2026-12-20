/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.eval
import net.sergeych.lyng.obj.ObjBool
import kotlin.test.Test
import kotlin.test.assertEquals

class LocalRealMemberInferenceRegressionTest {

    @Test
    fun sqrtInitializedLocalVarKeepsRealReceiverTypeForMembers() = runTest {
        val result = eval(
            """
            fun probe(T: Real, c: Real, g: Real): Bool {
                fun passthrough(h: Real): Real = h / c

                val term = 1.0 + g * T / c
                val sqrtTerm = sqrt(1.0 + 2.0 * g * T / c)
                assert(sqrtTerm is Real)
                assert(!sqrtTerm.isNaN())
                var h = (c * c / g) * (term - sqrtTerm)
                assert(passthrough(h) >= 0.0)
                assert(h is Real)
                !h.isNaN()
            }

            probe(6.0, 340.0, 9.81)
            """.trimIndent()
        )

        assertEquals(ObjBool(true), result)
    }
}
