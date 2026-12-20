/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.bridge.globalBinder
import net.sergeych.lyng.obj.ObjVoid
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PrintlnOverrideTest {

    @Test
    fun testPrintlnOverrideWithAddFn() = runTest {
        val scope = Script.newScope()
        val output = mutableListOf<String>()

        // Override println with addFn
        scope.addFn("println") {
            val list = mutableListOf<String>()
            for (a in args.list) {
                list.add(toStringOf(a).value)
            }
            output.add(list.joinToString(" "))
            ObjVoid
        }

        scope.createChildScope().eval("""
            println("top level")
            fun nested() {
                println("inside function")
                fun deep_nested() {
                    println("deeply nested")
                }
                deep_nested()
            }
            nested()
            if (true) {
                println("inside block")
            }
        """.trimIndent())

        assertEquals(listOf("top level", "inside function", "deeply nested", "inside block"), output)
    }

    @Test
    fun testPrintlnOverrideWithGlobalBinder() = runTest {
        val scope = Script.newScope()
        val output = mutableListOf<String>()

        // Override println with globalBinder
        scope.globalBinder().bindGlobalFun("println") {
            val sb = StringBuilder()
            for (i in 0 until args.size) {
                if (i > 0) sb.append(" ")
                sb.append(string(i))
            }
            output.add(sb.toString())
            ObjVoid
        }

        scope.eval("""
            println("gb top level")
            fun gb_nested() {
                println("gb inside function")
            }
            gb_nested()
        """.trimIndent())

        assertEquals(listOf("gb top level", "gb inside function"), output)
    }

    @Test
    fun testExceptionPrintStackTraceFormatsPrimaryFrameBlock() = runTest {
        val scope = Script.newScope()
        val output = mutableListOf<String>()

        scope.globalBinder().bindGlobalFun("println") {
            val sb = StringBuilder()
            for (i in 0 until args.size) {
                if (i > 0) sb.append(" ")
                sb.append(string(i))
            }
            output.add(sb.toString())
            ObjVoid
        }

        scope.eval(
            """
            fun boom() {
                val arr = [10, 20, 30]
                var a = 10
                var b = arr[a]
                b
            }
            try {
                boom()
            } catch (e) {
                e.printStackTrace()
            }
            """.trimIndent()
        )

        assertTrue(output.isNotEmpty())
        assertEquals(
            "IndexOutOfBoundsException: Index 10 out of bounds for length 3 at eval:4:9:",
            output[0]
        )
        assertEquals("var b = arr[a]", output[1])
        assertEquals("--------^", output[2])
        assertTrue(output.size >= 4)
        assertFalse(output.any { it == "        at eval:4:9: var b = arr[a]" })
    }
}
