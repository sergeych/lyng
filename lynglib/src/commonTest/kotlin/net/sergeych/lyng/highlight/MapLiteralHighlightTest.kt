/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.highlight

import kotlin.test.Test
import kotlin.test.assertTrue

class MapLiteralHighlightTest {

    private fun spansToLabeled(text: String, spans: List<HighlightSpan>): List<Pair<String, HighlightKind>> =
        spans.map { text.substring(it.range.start, it.range.endExclusive) to it.kind }

    @Test
    fun highlightsMapLiteralBasics() {
        val text = """
            val x = 2
            val m = { "a": 1, b: , ...base, }
        """.trimIndent()

        val spans = SimpleLyngHighlighter().highlight(text)
        val labeled = spansToLabeled(text, spans)

        // Brace punctuation
        assertTrue(labeled.any { it.first == "{" && it.second == HighlightKind.Punctuation })
        assertTrue(labeled.any { it.first == "}" && it.second == HighlightKind.Punctuation })

        // String key and number value
        assertTrue(labeled.any { it.first == "\"a\"" && it.second == HighlightKind.String })
        assertTrue(labeled.any { it.first == "1" && it.second == HighlightKind.Number })

        // Identifier key and shorthand (b:)
        assertTrue(labeled.any { it.first == "b" && it.second == HighlightKind.Identifier })
        // The colon after key is punctuation
        assertTrue(labeled.any { it.first == ":" && it.second == HighlightKind.Punctuation })

        // Spread operator
        assertTrue(labeled.any { it.first == "..." && it.second == HighlightKind.Operator })

        // Trailing comma
        assertTrue(labeled.any { it.first == "," && it.second == HighlightKind.Punctuation })
    }
}
