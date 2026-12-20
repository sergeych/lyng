/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.idea.highlight

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.psi.tree.IElementType

class LyngSyntaxHighlighter : SyntaxHighlighter {
    override fun getHighlightingLexer(): Lexer = LyngLexer()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> = when (tokenType) {
        LyngTokenTypes.KEYWORD -> pack(LyngHighlighterColors.KEYWORD)
        LyngTokenTypes.STRING -> pack(LyngHighlighterColors.STRING)
        LyngTokenTypes.NUMBER -> pack(LyngHighlighterColors.NUMBER)
        LyngTokenTypes.LINE_COMMENT -> pack(LyngHighlighterColors.LINE_COMMENT)
        LyngTokenTypes.BLOCK_COMMENT -> pack(LyngHighlighterColors.BLOCK_COMMENT)
        LyngTokenTypes.PUNCT -> pack(LyngHighlighterColors.PUNCT)
        LyngTokenTypes.IDENTIFIER -> pack(LyngHighlighterColors.IDENTIFIER)
        LyngTokenTypes.LABEL -> pack(LyngHighlighterColors.LABEL)
        else -> emptyArray()
    }

    private fun pack(vararg keys: TextAttributesKey): Array<TextAttributesKey> = arrayOf(*keys)
}
