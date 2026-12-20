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

class UndefinedSymbolDiagnosticTest {

    @Test
    fun laterDeclaredTopLevelSymbolReportsUndefinedNameAtUseSite() = runTest {
        val ex = assertFailsWith<ScriptError> {
            eval(
                """
                var x = 7.0
                val hinv = 1/h
                var h = x
                """.trimIndent()
            )
        }

        assertEquals(1, ex.pos.line)
        assertEquals(13, ex.pos.column)
        assertContains(ex.errorMessage, "symbol 'h' is not defined")
    }
}
