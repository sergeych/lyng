/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */


package net.sergeych.lyng.tools

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.miniast.BuiltinDocRegistry
import kotlin.test.Test
import kotlin.test.assertTrue

class ReproInstantErrorTest {

    @Test
    fun testInstantResolutionOnFirstPass() = runTest {
        // Clear the registry to simulate fresh start
        BuiltinDocRegistry.clearModule("lyng.stdlib")
        BuiltinDocRegistry.clearModule("lyng.time")
        
        val code = """
            import lyng.time

            fun fff() {
                Instant.now()
            }
        """.trimIndent()

        // Analyze without any prior "touches"
        val result = LyngLanguageTools.analyze(code)
        
        // Check if there are any errors related to Instant
        val instantErrors = result.diagnostics.filter { it.message.contains("Instant") }
        
        assertTrue(instantErrors.isEmpty(), "Should not have Instant-related errors on first pass, but got: ${instantErrors.joinToString { it.message }}")
    }
}
