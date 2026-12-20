/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.PerfFlags
import net.sergeych.lyng.eval
import kotlin.test.Test
import kotlin.test.assertEquals

class ScopePoolingRegressionTest {

    @Test
    fun testPooledScopeInstance() = runTest {
        val saved = PerfFlags.SCOPE_POOL
        PerfFlags.SCOPE_POOL = true
        try {
            val result = eval("""
                class A {
                    fun test() {
                        // println is a global function
                        println("Calling println from A")
                        "method ok"
                    }
                }
                
                // Use a transient scope (lambda) to create the instance
                val creator = { A() }
                val a = creator()
                
                // Re-use the pool to ensure the scope used above is reset/repurposed
                val other = { 1 + 2 }
                other()
                other()
                
                // Now call method on 'a'. It should still find global 'println'
                a.test()
            """.trimIndent())
            assertEquals("method ok", result.toString())
        } finally {
            PerfFlags.SCOPE_POOL = saved
        }
    }
}
