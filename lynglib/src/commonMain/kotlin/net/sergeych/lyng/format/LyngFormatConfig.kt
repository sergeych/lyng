/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.format

enum class LyngStringDelimiterPolicy {
    Preserve,
    PreferFewerEscapes,
}

/**
 * Formatting configuration for Lyng source code.
 * Defaults are Kotlin-like.
 */
data class LyngFormatConfig(
    val indentSize: Int = 4,
    val useTabs: Boolean = false,
    val continuationIndentSize: Int = 4,
    val maxLineLength: Int = 120,
    val applySpacing: Boolean = false,
    val applyWrapping: Boolean = false,
    val trailingComma: Boolean = false,
    val stringDelimiterPolicy: LyngStringDelimiterPolicy = LyngStringDelimiterPolicy.Preserve,
) {
    init {
        require(indentSize > 0) { "indentSize must be > 0" }
        require(continuationIndentSize > 0) { "continuationIndentSize must be > 0" }
        require(maxLineLength > 0) { "maxLineLength must be > 0" }
    }
}
