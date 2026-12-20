/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.bytecode

import net.sergeych.lyng.Pos

class BytecodeCompileException(
    message: String,
    val pos: Pos? = null,
) : RuntimeException(message) {
    override fun toString(): String =
        pos?.let { "${super.toString()} at $it" } ?: super.toString()
}
