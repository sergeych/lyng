/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

import kotlin.experimental.ExperimentalNativeApi

@OptIn(ExperimentalNativeApi::class)
actual fun getPlatformDetails(): PlatformDetails {
    return PlatformDetails(
        name = Platform.osFamily.name,
        version = "unknown", 
        arch = Platform.cpuArchitecture.name,
        kernelVersion = getNativeKernelVersion()
    )
}

internal expect fun getNativeKernelVersion(): String?

actual fun isProcessSupported(): Boolean = isNativeProcessSupported()

internal expect fun isNativeProcessSupported(): Boolean

actual fun getSystemProcessRunner(): LyngProcessRunner = getNativeProcessRunner()

internal expect fun getNativeProcessRunner(): LyngProcessRunner
