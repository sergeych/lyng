/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toKString
import platform.posix.getenv

@OptIn(ExperimentalForeignApi::class)
actual object Benchmarks {
    actual val enabled: Boolean = run {
        fun parse(v: String?): Boolean =
            v == "true" || v == "1" || v == "yes"
        val b = getenv("BENCHMARKS")?.toKString()?.lowercase()
        val l = getenv("LYNG_BENCHMARKS")?.toKString()?.lowercase()
        parse(b) || parse(l)
    }
}
