/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.tools

import kotlin.time.Clock

inline fun bm(text: String="", f: ()->Unit) {
    val start = Clock.System.now()
    f()
    println("$text: ${Clock.System.now() - start}")
}