/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Minimal fallback docs seeding for `lyng.io.process` used only inside the IDEA plugin
 * when external docs module (lyngio) is not present on the classpath.
 */
package net.sergeych.lyng.idea.docs

import net.sergeych.lyng.miniast.BuiltinDocRegistry
import net.sergeych.lyng.miniast.ParamDoc
import net.sergeych.lyng.miniast.type

internal object ProcessDocsFallback {
    @Volatile
    private var seeded = false

    fun ensureOnce(): Boolean {
        if (seeded) return true
        synchronized(this) {
            if (seeded) return true
            BuiltinDocRegistry.module("lyng.io.process") {
                classDoc(name = "Process", doc = "Process execution and control.") {
                    method(
                        name = "execute",
                        doc = "Execute a process with arguments.",
                        params = listOf(ParamDoc("executable", type("lyng.String")), ParamDoc("args", type("lyng.List"))),
                        returns = type("RunningProcess"),
                        isStatic = true
                    )
                    method(
                        name = "shell",
                        doc = "Execute a command via system shell.",
                        params = listOf(ParamDoc("command", type("lyng.String"))),
                        returns = type("RunningProcess"),
                        isStatic = true
                    )
                }

                classDoc(name = "RunningProcess", doc = "Handle to a running process.") {
                    method(name = "stdout", doc = "Get standard output stream as a Flow of lines.", returns = type("lyng.Flow"))
                    method(name = "stderr", doc = "Get standard error stream as a Flow of lines.", returns = type("lyng.Flow"))
                    method(name = "waitFor", doc = "Wait for the process to exit.", returns = type("lyng.Int"))
                    method(name = "signal", doc = "Send a signal to the process.", params = listOf(ParamDoc("signal", type("lyng.String"))))
                    method(name = "destroy", doc = "Forcefully terminate the process.")
                }

                valDoc(name = "Process", doc = "Process execution and control.", type = type("Process"))
                valDoc(name = "RunningProcess", doc = "Handle to a running process.", type = type("RunningProcess"))
            }
            seeded = true
            return true
        }
    }
}
