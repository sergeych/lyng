/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.ScriptError
import net.sergeych.lyng.eval
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class CalculusDiagnosticRegressionTest {

    @Test
    fun undefinedHInCalculusSnippetReportsPreciseDiagnostic() = runTest {
        val ex = assertFailsWith<ScriptError> {
            eval(
                """
                var x = 7.0
                // глубина по звуку падения
                val m = 1 // kg
                val d = 0.06 // 6 cm
                val c = 340 // скор. звука
                val g = 9.82
                var cnt = 0
                var t = x
                var message = ""
                val hinv = 1/h
                var h = c*c/g*(1 + g*t/c -sqrt(1+2*g*t/c))
                assert(h is Real)
                assert(!h.isNaN())
                """.trimIndent()
            )
        }

        assertEquals(9, ex.pos.line)
        assertEquals(13, ex.pos.column)
        assertContains(ex.errorMessage, "symbol 'h' is not defined")
        assertContains(ex.message ?: "", "val hinv = 1/h")
    }
}
