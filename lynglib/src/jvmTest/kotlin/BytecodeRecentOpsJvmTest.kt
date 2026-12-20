/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.Compiler
import net.sergeych.lyng.Script
import net.sergeych.lyng.toSource
import net.sergeych.lyng.bytecode.CmdDisassembler
import net.sergeych.lyng.bytecode.CmdFunction
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class BytecodeRecentOpsJvmTest {

    @Test
    fun moduleDeclsAvoidCallableCallSlots() = runTest {
        val script = """
            class A {}
            fun f() { 1 }
            enum E { one }
        """.trimIndent()
        val compiled = Compiler.compile(script.toSource(), Script.defaultImportManager)
        val field = Script::class.java.getDeclaredField("moduleBytecode")
        field.isAccessible = true
        val moduleFn = field.get(compiled) as? CmdFunction
        assertNotNull(moduleFn, "module bytecode missing")
        val disasm = CmdDisassembler.disassemble(moduleFn)
        assertTrue(!disasm.contains("CALL_SLOT"), disasm)
        assertTrue(!disasm.contains("Callable@"), disasm)
        assertTrue(disasm.contains("DECL_CLASS"), disasm)
        assertTrue(disasm.contains("DECL_FUNCTION"), disasm)
        assertTrue(disasm.contains("DECL_ENUM"), disasm)
    }
}
