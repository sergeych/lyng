/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.miniast

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.Compiler
import net.sergeych.lyng.Script
import net.sergeych.lyng.Source
import net.sergeych.lyng.binding.Binder
import kotlin.test.Test
import kotlin.test.assertEquals

class ParamTypeInferenceTest {

    @Test
    fun testParameterTypeInference() = runTest {
        val code = """
            class A {
                fun foo(p: String) {
                    p.
                }
            }
            
            fun bar(q: Int) {
                q.
            }
        """.trimIndent()

        val sink = MiniAstBuilder()
        Compiler.compileWithResolution(
            Source("<eval>", code.trimIndent()),
            Script.defaultImportManager,
            miniSink = sink
        )
        val mini = sink.build()!!
        val binding = Binder.bind(code, mini)

        val dotPosQ = code.indexOf("q.") + 1
        val receiverClassQ = DocLookupUtils.guessReceiverClassViaMini(mini, code, dotPosQ, listOf("lyng.stdlib"), binding)
        assertEquals("Int", receiverClassQ, "Should infer type of parameter q in top-level function")

        val dotPosP = code.indexOf("p.") + 1
        val receiverClassP = DocLookupUtils.guessReceiverClassViaMini(mini, code, dotPosP, listOf("lyng.stdlib"), binding)
        assertEquals("String", receiverClassP, "Should infer type of parameter p in member function")
    }
}
