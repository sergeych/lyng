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

class ReproInstantErrorStrictTest {

    @Test
    fun unknownMemberNoDiagnosticInStrictMode() = runTest {
        // Clear the registry to simulate fresh start
        BuiltinDocRegistry.clearModule("lyng.stdlib")
        BuiltinDocRegistry.clearModule("lyng.time")
        
        val code = """
            import lyng.time

            fun fff() {
                Instant.nowWrong()
            }
        """.trimIndent()

        val provider = IdeLenientImportProvider.create()
        val result = LyngLanguageTools.analyze(
            LyngAnalysisRequest(
                text = code,
                importProvider = provider,
                allowUnresolvedRefs = false
            )
        )
        
        println("[DEBUG_LOG] Diagnostics: ${result.diagnostics.joinToString { "${it.severity}: ${it.message}" }}")
        println("[DEBUG_LOG] Resolution Errors: ${result.resolution?.errors?.joinToString { it.message }}")
        
        val errors = result.diagnostics.filter { it.severity == LyngDiagnosticSeverity.Error }
        assertTrue(errors.isEmpty(), "Compiler does not report unknown member at analysis stage; diagnostics were: ${errors.joinToString { it.message }}")
    }

    @Test
    fun instantNowResolvesWhenStrict() = runTest {
        // Clear the registry to simulate fresh start
        BuiltinDocRegistry.clearModule("lyng.stdlib")
        BuiltinDocRegistry.clearModule("lyng.time")
        
        val code = """
            import lyng.time

            fun fff() {
                Instant.now()
            }
        """.trimIndent()

        val provider = IdeLenientImportProvider.create()
        val result = LyngLanguageTools.analyze(
            LyngAnalysisRequest(
                text = code,
                importProvider = provider,
                allowUnresolvedRefs = false
            )
        )
        
        println("[DEBUG_LOG] Diagnostics: ${result.diagnostics.joinToString { "${it.severity}: ${it.message}" }}")
        println("[DEBUG_LOG] Resolution Errors: ${result.resolution?.errors?.joinToString { it.message }}")
        
        val errors = result.diagnostics.filter { it.severity == LyngDiagnosticSeverity.Error }
        assertTrue(errors.isEmpty(), "Should not have any errors, but got: ${errors.joinToString { it.message }}")
    }
}
