/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */


import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.Script
import net.sergeych.lyng.ScriptError
import kotlin.test.Test
import kotlin.test.assertFailsWith

class ClosedClassTest {
    @Test
    fun testClosedClass() = runTest {
        val scope = Script.newScope()
        scope.eval("""
            closed class MyClosedClass {
                fun foo() = 42
            }
        """.trimIndent())
        
        assertFailsWith<ScriptError> {
            scope.eval("""
                class SubClass : MyClosedClass()
            """.trimIndent())
        }
    }

    @Test
    fun testStdlibClosedClasses() = runTest {
        val scope = Script.newScope()
        
        assertFailsWith<ScriptError> {
            scope.eval("class MyInt : Int()")
        }
        assertFailsWith<ScriptError> {
            scope.eval("class MyReal : Real()")
        }
        assertFailsWith<ScriptError> {
            scope.eval("class MyString : String()")
        }
        assertFailsWith<ScriptError> {
            scope.eval("class MyBool : Bool()")
        }
    }
}
