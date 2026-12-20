/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.docs

/**
 * Console docs are declared in `lyngio/stdlib/lyng/io/console.lyng`.
 * Keep this shim for compatibility with reflective loaders.
 */
object ConsoleBuiltinDocs {
    fun ensure() {
        // No Kotlin-side doc registration: console.lyng is the source of truth.
    }
}
