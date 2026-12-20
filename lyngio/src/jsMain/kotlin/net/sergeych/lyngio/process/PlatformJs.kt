/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

actual fun getPlatformDetails(): PlatformDetails {
    return PlatformDetails(
        name = "JavaScript",
        version = "unknown",
        arch = "unknown"
    )
}

actual fun isProcessSupported(): Boolean = false

actual fun getSystemProcessRunner(): LyngProcessRunner {
    throw UnsupportedOperationException("Processes are not supported on JS")
}
