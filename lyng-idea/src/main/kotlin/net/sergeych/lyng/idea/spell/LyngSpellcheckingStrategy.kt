/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea.spell

import com.intellij.psi.PsiElement
import com.intellij.spellchecker.tokenizer.SpellcheckingStrategy
import com.intellij.spellchecker.tokenizer.Tokenizer
import net.sergeych.lyng.idea.highlight.LyngTokenTypes
import net.sergeych.lyng.idea.psi.LyngElementTypes

/**
 * Standard IntelliJ spellchecking strategy for Lyng.
 * Uses the simplified PSI structure to identify declarations.
 */
class LyngSpellcheckingStrategy : SpellcheckingStrategy() {
    override fun getTokenizer(element: PsiElement?): Tokenizer<*> {
        val type = element?.node?.elementType
        return when (type) {
            LyngTokenTypes.LINE_COMMENT, LyngTokenTypes.BLOCK_COMMENT -> TEXT_TOKENIZER
            LyngTokenTypes.STRING -> TEXT_TOKENIZER
            LyngElementTypes.NAME_IDENTIFIER,
            LyngElementTypes.PARAMETER_NAME,
            LyngElementTypes.ENUM_CONSTANT_NAME -> TEXT_TOKENIZER
            else -> super.getTokenizer(element)
        }
    }
}
