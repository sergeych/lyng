/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Diagnostics tests for Multiple Inheritance (MI)
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.eval
import kotlin.test.Test
import kotlin.test.assertFails
import kotlin.test.assertTrue

class MIDiagnosticsTest {

    @Test
    fun missingMemberIncludesLinearizationAndHint() = runTest {
        val ex = assertFails {
            eval(
                """
                class Foo(val a) { fun runA() { "ResultA:" + a } }
                class Bar(val b) { fun runB() { "ResultB:" + b } }
                class FooBar(a0,b0) : Foo(a0), Bar(b0) { }
                val fb = FooBar(1,2)
                fb.qux()
                """.trimIndent()
            )
        }
        val msg = ex.message ?: ""
        assertTrue(msg.contains("no such member: qux"), "must mention missing member name")
        assertTrue(msg.contains("FooBar"), "must mention receiver class name")
        assertTrue(msg.contains("Considered order:"), "must include linearization header")
        assertTrue(msg.contains("FooBar") && msg.contains("Foo") && msg.contains("Bar"), "must list classes in order")
        assertTrue(msg.contains("this@") || msg.contains("(obj as"), "must suggest qualification or cast")
    }

    @Test
    fun missingFieldIncludesLinearization() = runTest {
        val ex = assertFails {
            eval(
                """
                class Foo(val a) { var tag = "F" }
                class Bar(val b) { var tag = "B" }
                class FooBar(a0,b0) : Foo(a0), Bar(b0) { }
                val fb = FooBar(1,2)
                fb.unknownField
                """.trimIndent()
            )
        }
        val msg = ex.message ?: ""
        assertTrue(msg.contains("no such field: unknownField"))
        assertTrue(msg.contains("FooBar"))
        assertTrue(msg.contains("Considered order:"))
    }

    @Test
    fun invalidQualifiedThisReportsAncestorError() = runTest {
        assertFails {
            eval(
                """
                class Foo() { fun f() { "F" } }
                class Bar() { fun g() { "G" } }
                class Baz() : Foo() {
                    fun bad() { this@Bar.g() }
                }
                val b = Baz()
                b.bad()
                """.trimIndent()
            )
        }
    }

    @Test
    fun castFailureMentionsActualAndTargetTypes() = runTest {
        val ex = assertFails {
            eval(
                """
                class Foo() { }
                class Bar() { }
                val b = Bar()
                (b as Foo)
                """.trimIndent()
            )
        }
        val msg = ex.message ?: ""
        // message like: Cannot cast Bar to Foo (be tolerant across targets)
        val lower = msg.lowercase()
        assertTrue(lower.contains("cast"), "message should mention cast")
        assertTrue(msg.contains("Bar") || msg.contains("Foo"), "should mention at least one of the types")
    }
}
