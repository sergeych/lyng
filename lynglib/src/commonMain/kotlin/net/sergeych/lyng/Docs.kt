/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

/**
 * Lightweight documentation payload for symbols defined from Kotlin code (built-ins, stdlib, host bindings).
 *
 * The [summary] is optional; if not provided, it will be derived as the first non-empty line of [raw].
 * Simple tag lines like "@since 1.0" can be stored in [tags] when needed.
 */
data class DocString(
    val raw: String,
    val summary: String? = null,
    val tags: Map<String, List<String>> = emptyMap()
) {
    val effectiveSummary: String? by lazy {
        summary ?: raw.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }
    }

    companion object {
        /** Convenience to create a [DocString] taking the first non-empty line as a summary. */
        fun of(text: String, tags: Map<String, List<String>> = emptyMap()): DocString = DocString(text, null, tags)
    }
}
