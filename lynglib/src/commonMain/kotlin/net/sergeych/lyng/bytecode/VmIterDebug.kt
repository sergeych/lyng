/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.bytecode

internal expect val vmIterDebugEnabled: Boolean

internal expect fun vmIterDebugWrite(message: String, error: Throwable? = null)

internal inline fun vmIterDebug(message: () -> String) {
    if (vmIterDebugEnabled) {
        vmIterDebugWrite(message())
    }
}

internal inline fun vmIterDebug(error: Throwable, message: () -> String) {
    if (vmIterDebugEnabled) {
        vmIterDebugWrite(message(), error)
    }
}
