/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

import kotlinx.cinterop.*
import platform.posix.*

@OptIn(ExperimentalForeignApi::class)
internal actual fun getNativeKernelVersion(): String? {
    return memScoped {
        val u = alloc<utsname>()
        if (uname(u.ptr) == 0) {
            u.release.toKString()
        } else null
    }
}

internal actual fun isNativeProcessSupported(): Boolean = true

internal actual fun getNativeProcessRunner(): LyngProcessRunner = PosixProcessRunner
