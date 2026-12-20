/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.docs

import net.sergeych.lyng.miniast.BuiltinDocRegistry
import net.sergeych.lyng.miniast.ParamDoc
import net.sergeych.lyng.miniast.type

object ProcessBuiltinDocs {
    private var registered = false

    fun ensure() {
        if (registered) return
        BuiltinDocRegistry.module("lyng.io.process") {
            classDoc(
                name = "Process",
                doc = "Process execution and control."
            ) {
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

            classDoc(
                name = "Platform",
                doc = "Platform information."
            ) {
                method(
                    name = "details",
                    doc = "Get platform core details.",
                    returns = type("lyng.Map"),
                    isStatic = true
                )
                method(
                    name = "isSupported",
                    doc = "Check if processes are supported on this platform.",
                    returns = type("lyng.Bool"),
                    isStatic = true
                )
            }

            classDoc(
                name = "RunningProcess",
                doc = "Handle to a running process."
            ) {
                method(
                    name = "stdout",
                    doc = "Get standard output stream as a Flow of lines.",
                    returns = type("lyng.Flow")
                )
                method(
                    name = "stderr",
                    doc = "Get standard error stream as a Flow of lines.",
                    returns = type("lyng.Flow")
                )
                method(
                    name = "signal",
                    doc = "Send a signal to the process (e.g. 'SIGINT', 'SIGTERM', 'SIGKILL').",
                    params = listOf(ParamDoc("signal", type("lyng.String")))
                )
                method(
                    name = "waitFor",
                    doc = "Wait for the process to exit and return its exit code.",
                    returns = type("lyng.Int")
                )
                method(
                    name = "destroy",
                    doc = "Forcefully terminate the process."
                )
            }

            // Top-level exported constants
            valDoc(
                name = "Process",
                doc = "Process execution and control.",
                type = type("Process")
            )
            valDoc(
                name = "Platform",
                doc = "Platform information.",
                type = type("Platform")
            )
            valDoc(
                name = "RunningProcess",
                doc = "Handle to a running process.",
                type = type("RunningProcess")
            )
        }
        registered = true
    }
}
