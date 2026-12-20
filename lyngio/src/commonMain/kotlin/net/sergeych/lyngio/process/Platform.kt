/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

/**
 * Platform core details.
 */
data class PlatformDetails(
    val name: String,
    val version: String,
    val arch: String,
    val kernelVersion: String? = null
)

/**
 * Get the current platform core details.
 */
expect fun getPlatformDetails(): PlatformDetails

/**
 * Check whether the current platform supports processes and shell execution.
 */
expect fun isProcessSupported(): Boolean

/**
 * Get the system default [LyngProcessRunner].
 * Throws [UnsupportedOperationException] if processes are not supported on this platform.
 */
expect fun getSystemProcessRunner(): LyngProcessRunner
