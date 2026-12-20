/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.io.process

import kotlinx.coroutines.runBlocking
import net.sergeych.lyng.Compiler
import net.sergeych.lyng.ExecutionError
import net.sergeych.lyng.Script
import net.sergeych.lyngio.process.security.PermitAllProcessAccessPolicy
import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class LyngProcessModuleTest {

    @Test
    fun testLyngProcess() = runBlocking {
        val scope = Script.newScope()
        createProcessModule(PermitAllProcessAccessPolicy, scope)
        
        val code = """
            import lyng.io.process
            
            var p = Process.execute("echo", ["hello", "lyng"])
            var output = []
            for (line in p.stdout()) {
                output.add(line)
            }
            p.waitFor()
            output
        """.trimIndent()
        
        val script = Compiler.compile(code)
        val result = script.execute(scope)
        assertTrue(result.inspect(scope).contains("hello lyng"))
    }

    @Test
    fun testLyngShell() = runBlocking {
        val scope = Script.newScope()
        createProcessModule(PermitAllProcessAccessPolicy, scope)
        
        val code = """
            import lyng.io.process
            
            var p = Process.shell("echo 'shell lyng'")
            var output = ""
            for (line in p.stdout()) {
                output = output + line
            }
            p.waitFor()
            output
        """.trimIndent()
        
        val script = Compiler.compile(code)
        val result = script.execute(scope)
        assertTrue(result.inspect(scope).contains("shell lyng"))
    }

    @Test
    fun testPlatformDetails() = runBlocking {
        val scope = Script.newScope()
        createProcessModule(PermitAllProcessAccessPolicy, scope)
        
        val code = """
            import lyng.io.process
            Platform.details()
        """.trimIndent()
        
        val script = Compiler.compile(code)
        val result = script.execute(scope)
        assertTrue(result.inspect(scope).contains("name"), "Result should contain 'name', but was: ${result.inspect(scope)}")
    }

    @Test
    fun testShellSugarCapturesOutput() = runBlocking {
        val scope = Script.newScope()
        createProcessModule(PermitAllProcessAccessPolicy, scope)

        val code = """
            import lyng.io.process

            val r = sh("echo shell-sugar")
            assert(r.out.trim() == "shell-sugar")
            assert(r.code == 0)
            assert(r.ok == true)
            true
        """.trimIndent()

        val script = Compiler.compile(code)
        val result = script.execute(scope)
        assertTrue(result.inspect(scope).contains("true"))
    }

    @Test
    fun testShellSugarStreamsLines() = runBlocking {
        val scope = Script.newScope()
        createProcessModule(PermitAllProcessAccessPolicy, scope)

        val code = """
            import lyng.io.process

            val lines: List<String> = []
            for (line in sh("echo one && echo two").lines) {
                lines.add(line)
            }
            lines.joinToString(",")
        """.trimIndent()

        val script = Compiler.compile(code)
        val result = script.execute(scope)
        assertTrue(result.inspect(scope).contains("one,two"))
    }

    @Test
    fun testExecSugarCapturesOutput() = runBlocking {
        val scope = Script.newScope()
        createProcessModule(PermitAllProcessAccessPolicy, scope)

        val code = """
            import lyng.io.process

            exec("echo", ["exec-sugar"]).out.trim()
        """.trimIndent()

        val script = Compiler.compile(code)
        val result = script.execute(scope)
        assertTrue(result.inspect(scope).contains("exec-sugar"))
    }

    @Test
    fun testShellSugarCheckFailsOnNonZeroExit() = runBlocking {
        val scope = Script.newScope()
        createProcessModule(PermitAllProcessAccessPolicy, scope)

        val code = """
            import lyng.io.process

            sh("echo check-failed && exit 7").check()
        """.trimIndent()

        val script = Compiler.compile(code)
        assertFailsWith<ExecutionError> {
            script.execute(scope)
        }
        Unit
    }
}
