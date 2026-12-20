/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych

import kotlin.system.exitProcess

// Allow tests to override JVM exit behavior without terminating the whole VM.
// In production, this points to exitProcess; tests can replace it to throw.
@PublishedApi
internal var jvmExitImpl: (Int) -> Nothing = { code -> exitProcess(code) }

internal actual class CliPlatformShutdownHooks private constructor(
    private val shutdownHook: Thread?
) {
    actual fun uninstall() {
        val hook = shutdownHook ?: return
        runCatching {
            Runtime.getRuntime().removeShutdownHook(hook)
        }
    }

    actual companion object {
        actual fun install(runtime: CliExecutionRuntime): CliPlatformShutdownHooks {
            val hook = Thread(
                {
                    runtime.shutdownBlocking()
                },
                "lyng-cli-shutdown"
            )
            return runCatching {
                Runtime.getRuntime().addShutdownHook(hook)
                CliPlatformShutdownHooks(hook)
            }.getOrElse {
                CliPlatformShutdownHooks(null)
            }
        }
    }
}

actual fun exit(code: Int) {
    jvmExitImpl(code)
}
