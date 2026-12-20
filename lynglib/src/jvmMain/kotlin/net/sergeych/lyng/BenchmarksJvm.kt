/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

actual object Benchmarks {
    actual val enabled: Boolean = run {
        val p = System.getProperty("LYNG_BENCHMARKS")?.lowercase()
        val e = System.getenv("BENCHMARKS")?.lowercase()
        fun parse(v: String?): Boolean =
            v == "true" || v == "1" || v == "yes"
        parse(p) || parse(e)
    }
}
