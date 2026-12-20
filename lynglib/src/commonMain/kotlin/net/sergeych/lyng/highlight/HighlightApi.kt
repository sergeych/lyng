/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Cross-platform highlighting API for the Lyng language.
 */
package net.sergeych.lyng.highlight

/** Represents a half-open character range [start, endExclusive). */
data class TextRange(val start: Int, val endExclusive: Int) {
    init { require(start <= endExclusive) { "Invalid range: $start..$endExclusive" } }
}

/** Kinds of tokens for syntax highlighting. */
enum class HighlightKind {
    Keyword,
    TypeName,
    Identifier,
    Number,
    String,
    Char,
    Regex,
    Comment,
    Operator,
    Punctuation,
    Label,
    Directive,
    Error,
    /** Enum constant (both declaration and usage). */
    EnumConstant,
}

/** A highlighted span: character range and its semantic/lexical kind. */
data class HighlightSpan(val range: TextRange, val kind: HighlightKind)

/** Base interface for Lyng syntax highlighters. */
interface LyngHighlighter {
    /**
     * Produce highlight spans for the given [text]. Spans are non-overlapping and
     * ordered by start position. Adjacent spans of the same kind may be merged.
     */
    fun highlight(text: String): List<HighlightSpan>
}
