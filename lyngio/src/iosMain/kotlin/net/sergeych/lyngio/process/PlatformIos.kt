/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

internal actual fun getNativeKernelVersion(): String? = null

internal actual fun isNativeProcessSupported(): Boolean = false

internal actual fun getNativeProcessRunner(): LyngProcessRunner {
    throw UnsupportedOperationException("Processes are not supported on iOS")
}
