/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng_cli

import kotlinx.coroutines.runBlocking
import net.sergeych.baseScopeDefer
import org.junit.Test
import kotlin.io.path.createTempDirectory

class FsIntegrationJvmTest {

    @Test
    fun scopeHasFsModuleInstalled() {
        runBlocking {
            val scope = baseScopeDefer.await()
            // Ensure we can import the FS module and use Path bindings from Lyng script
            val dir = createTempDirectory("lyng_cli_fs_test_")
            try {
                val file = dir.resolve("hello.txt")
                val filePath = file.toString().replace("\\", "\\\\")
                // Drive the operation via Lyng code to validate bindings end-to-end
                scope.eval(
                    """
                    import lyng.io.fs
                    val p = Path("${filePath}")
                    p.writeUtf8("hello from cli test")
                    assertEquals(true, p.exists())
                    assertEquals("hello from cli test", p.readUtf8())
                    """.trimIndent()
                )
            } finally {
                dir.toFile().deleteRecursively()
            }
        }
    }

    @Test
    fun scopeHasFsSeesRealFs() {
        runBlocking {
            val scope = baseScopeDefer.await()
            // Drive the operation via Lyng code to validate bindings end-to-end
            scope.eval(
                """
                    import lyng.io.fs
                    // list current folder files
                    println( Path(".").list() )
                    """.trimIndent()
            )
        }
    }
}
