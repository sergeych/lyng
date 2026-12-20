/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

internal actual fun getNativeKernelVersion(): String? = null

internal actual fun isNativeProcessSupported(): Boolean = true

internal actual fun getNativeProcessRunner(): LyngProcessRunner = WindowsProcessRunner

object WindowsProcessRunner : LyngProcessRunner {
    override suspend fun execute(executable: String, args: List<String>): LyngProcess {
        throw UnsupportedOperationException("Windows native process execution not implemented yet")
    }

    override suspend fun shell(command: String): LyngProcess {
        return execute("cmd.exe", listOf("/c", command))
    }
}
