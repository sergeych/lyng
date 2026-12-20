/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.idea.highlight

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Test

class LyngLexerBacktickStringTest {

    @Test
    fun backtickStringGetsStringTokenAndColor() {
        val lexer = LyngLexer()
        val source = """val json = `{"name":"lyng","doc":"use \`quotes\`"}`"""
        lexer.start(source, 0, source.length, 0)

        val tokens = mutableListOf<Pair<String, String>>()
        while (lexer.tokenType != null) {
            val tokenText = source.substring(lexer.tokenStart, lexer.tokenEnd)
            tokens += lexer.tokenType.toString() to tokenText
            lexer.advance()
        }

        assertEquals(
            listOf(
                "KEYWORD" to "val",
                "WHITESPACE" to " ",
                "IDENTIFIER" to "json",
                "WHITESPACE" to " ",
                "PUNCT" to "=",
                "WHITESPACE" to " ",
                "STRING" to "`{\"name\":\"lyng\",\"doc\":\"use \\`quotes\\`\"}`"
            ),
            tokens
        )

        val highlighter = LyngSyntaxHighlighter()
        assertArrayEquals(
            arrayOf(LyngHighlighterColors.STRING),
            highlighter.getTokenHighlights(LyngTokenTypes.STRING)
        )
    }
}
