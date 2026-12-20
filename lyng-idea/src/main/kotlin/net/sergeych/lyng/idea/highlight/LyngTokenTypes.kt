/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea.highlight

import com.intellij.psi.tree.IElementType
import net.sergeych.lyng.idea.LyngLanguage

class LyngTokenType(debugName: String) : IElementType(debugName, LyngLanguage)

object LyngTokenTypes {
    val WHITESPACE = LyngTokenType("WHITESPACE")
    val LINE_COMMENT = LyngTokenType("LINE_COMMENT")
    val BLOCK_COMMENT = LyngTokenType("BLOCK_COMMENT")
    val STRING = LyngTokenType("STRING")
    val NUMBER = LyngTokenType("NUMBER")
    val KEYWORD = LyngTokenType("KEYWORD")
    val IDENTIFIER = LyngTokenType("IDENTIFIER")
    val LABEL = LyngTokenType("LABEL")
    val PUNCT = LyngTokenType("PUNCT")
    val BAD_CHAR = LyngTokenType("BAD_CHAR")
}
