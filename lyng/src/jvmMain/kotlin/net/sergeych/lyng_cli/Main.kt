/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng_cli

import net.sergeych.runMain

fun main(args: Array<String>) {
    if (args.contains("--benchmark")) {
        BenchmarkRunner.runAll()
        return
    }
    runMain(args)
}