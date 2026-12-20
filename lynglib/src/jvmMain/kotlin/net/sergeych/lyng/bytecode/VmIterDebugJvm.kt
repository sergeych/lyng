/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.bytecode

import java.io.File
import java.time.Instant

private fun parseEnabledFlag(value: String?): Boolean {
    return when (value?.lowercase()) {
        "1", "true", "yes", "on" -> true
        else -> false
    }
}

internal actual val vmIterDebugEnabled: Boolean = run {
    parseEnabledFlag(System.getProperty("LYNG_VM_ITER_DEBUG"))
        || parseEnabledFlag(System.getenv("LYNG_VM_ITER_DEBUG"))
}

private val vmIterLogFilePath: String =
    System.getenv("LYNG_VM_DEBUG_LOG")
        ?.takeIf { it.isNotBlank() }
        ?: "/tmp/lyng_vm_iter_debug.log"

private val vmIterLogLock = Any()

internal actual fun vmIterDebugWrite(message: String, error: Throwable?) {
    runCatching {
        val line = buildString {
            append(Instant.now().toString())
            append(" [vm-iter] ")
            append(message)
            append('\n')
            if (error != null) {
                append(error.stackTraceToString())
                append('\n')
            }
        }
        synchronized(vmIterLogLock) {
            File(vmIterLogFilePath).appendText(line)
        }
    }
}
