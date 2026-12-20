/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

@file:OptIn(ExperimentalForeignApi::class, ExperimentalForeignApi::class, ExperimentalForeignApi::class,
    ExperimentalForeignApi::class
)

package net.sergeych

import kotlinx.cinterop.*
import kotlin.native.concurrent.ThreadLocal
import platform.posix.fgets
import platform.posix.pclose
import platform.posix.popen
import platform.posix.signal
import platform.posix.atexit
import platform.posix.SIGINT
import platform.posix.SIGHUP
import platform.posix.SIGTERM
import kotlin.system.exitProcess

@ThreadLocal
private var activeCliRuntime: CliExecutionRuntime? = null

@ThreadLocal
private var nativeCliHooksInstalled: Boolean = false

private fun installNativeCliHooksOnce() {
    if (nativeCliHooksInstalled) return
    nativeCliHooksInstalled = true
    atexit(staticCFunction(::nativeCliAtExit))
    signal(SIGTERM, staticCFunction(::nativeCliSignalHandler))
    signal(SIGINT, staticCFunction(::nativeCliSignalHandler))
    signal(SIGHUP, staticCFunction(::nativeCliSignalHandler))
}

private fun nativeCliAtExit() {
    activeCliRuntime?.shutdownBlocking()
}

private fun nativeCliSignalHandler(signal: Int) {
    exitProcess(128 + signal)
}

actual class ShellCommandExecutor() {
    actual fun executeCommand(command: String): CommandResult {
        val outputBuilder = StringBuilder()
        val errorBuilder = StringBuilder()

        val fp = popen(command, "r") ?: return CommandResult(
            exitCode = -1,
            output = "",
            error = "Failed to execute command"
        )

        val buffer = ByteArray(4096)
        while (true) {
            val bytesRead = buffer.usePinned { pinned ->
                fgets(pinned.addressOf(0), buffer.size.convert(), fp)
            }
            if (bytesRead == null) break
            outputBuilder.append(bytesRead.toKString())
        }

        val status = pclose(fp)
        val exitCode = if (status == 0) 0 else 1

        return CommandResult(
            exitCode = exitCode,
            output = outputBuilder.toString().trim(),
            error = errorBuilder.toString().trim()
        )
    }

    actual companion object {
        actual fun create(): ShellCommandExecutor = ShellCommandExecutor()
    }
}

internal actual class CliPlatformShutdownHooks private constructor(
    private val runtime: CliExecutionRuntime
) {
    actual fun uninstall() {
        if (activeCliRuntime === runtime) {
            activeCliRuntime = null
        }
    }

    actual companion object {
        actual fun install(runtime: CliExecutionRuntime): CliPlatformShutdownHooks {
            installNativeCliHooksOnce()
            activeCliRuntime = runtime
            return CliPlatformShutdownHooks(runtime)
        }
    }
}

actual fun exit(code: Int) {
    exitProcess(code)
}
