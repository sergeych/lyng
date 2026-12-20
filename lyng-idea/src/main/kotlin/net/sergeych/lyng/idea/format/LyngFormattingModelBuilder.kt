/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea.format

import com.intellij.formatting.*
import com.intellij.lang.ASTNode
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.codeStyle.CodeStyleSettings

/**
 * Minimal formatting model: enables Reformat Code to at least re-apply indentation via LineIndentProvider
 * and normalize whitespace. We don’t implement a full PSI-based tree yet; this block treats the whole file
 * as a single formatting region and lets platform query line indents.
 */
class LyngFormattingModelBuilder : FormattingModelBuilder {
    override fun createModel(element: PsiElement, settings: CodeStyleSettings): FormattingModel {
        val file = element.containingFile
        val rootBlock = LineBlocksRootBlock(file, settings)
        return FormattingModelProvider.createFormattingModelForPsiFile(file, rootBlock, settings)
    }

    override fun getRangeAffectingIndent(file: PsiFile, offset: Int, elementAtOffset: ASTNode?): TextRange? = null
}

private class LineBlocksRootBlock(
    private val file: PsiFile,
    private val settings: CodeStyleSettings
) : Block {
    override fun getTextRange(): TextRange = TextRange(0, file.textLength)

    override fun getSubBlocks(): List<Block> = emptyList()

    override fun getWrap(): Wrap? = null
    override fun getIndent(): Indent? = Indent.getNoneIndent()
    override fun getAlignment(): Alignment? = null
    override fun getSpacing(child1: Block?, child2: Block): Spacing? = null
    override fun getChildAttributes(newChildIndex: Int): ChildAttributes = ChildAttributes(Indent.getNoneIndent(), null)
    override fun isIncomplete(): Boolean = false
    override fun isLeaf(): Boolean = true
}

// Intentionally no sub-blocks/spacing: indentation is handled by PreFormatProcessor + LineIndentProvider
