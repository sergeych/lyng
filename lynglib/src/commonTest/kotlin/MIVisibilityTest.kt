/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.eval
import kotlin.test.Test
import kotlin.test.assertFails

class MIVisibilityTest {

    @Test
    fun privateMethodNotVisibleInSubclass() = runTest {
        val code = """
            class Foo() {
                private fun secret() { "S" }
            }
            class Bar() : Foo() {
                fun trySecret() { this@Foo.secret() }
            }
            val b = Bar()
            // calling a wrapper that tries to access Foo.secret must fail
            b.trySecret()
        """.trimIndent()
        assertFails { eval(code) }
    }

    @Test
    fun protectedMethodNotVisibleFromUnrelatedEvenViaCast() = runTest {
        val code = """
            class Foo() { protected fun prot() { "P" } }
            class Bar() : Foo() { }
            val b = Bar()
            // Unrelated context tries to call through cast — should fail
            (b as Foo).prot()
        """.trimIndent()
        assertFails { eval(code) }
    }

    @Test
    fun privateFieldNotVisibleInSubclass() = runTest {
        val code = """
            class Foo() { private val x = "X" }
            class Bar() : Foo() { fun getX() { this@Foo.x } }
            val b = Bar()
            b.getX()
        """.trimIndent()
        assertFails { eval(code) }
    }

    @Test
    fun protectedFieldNotVisibleFromUnrelatedEvenViaCast() = runTest {
        // Not allowed from unrelated, even via cast
        val code = """
            class Foo() { protected val y = "Y" }
            class Bar() : Foo() { }
            val b = Bar()
            (b as Foo).y
        """.trimIndent()
        assertFails { eval(code) }
    }
}
