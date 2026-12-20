/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.console

import java.io.File
import java.time.Instant

private val flowDebugLogFilePath: String =
    System.getenv("LYNG_CONSOLE_DEBUG_LOG")
        ?.takeIf { it.isNotBlank() }
        ?: "/tmp/lyng_console_flow_debug.log"

private val flowDebugLogLock = Any()

internal actual fun consoleFlowDebug(message: String, error: Throwable?) {
    runCatching {
        val line = buildString {
            append(Instant.now().toString())
            append(" [console-flow] ")
            append(message)
            append('\n')
            if (error != null) {
                append(error.stackTraceToString())
                append('\n')
            }
        }
        synchronized(flowDebugLogLock) {
            File(flowDebugLogFilePath).appendText(line)
        }
    }
}
