/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.idea.navigation

import com.intellij.patterns.PlatformPatterns
import com.intellij.psi.*
import com.intellij.util.ProcessingContext
import net.sergeych.lyng.idea.LyngLanguage
import net.sergeych.lyng.idea.highlight.LyngTokenTypes
import net.sergeych.lyng.idea.util.LyngAstManager
import net.sergeych.lyng.miniast.DocLookupUtils

class LyngPsiReferenceContributor : PsiReferenceContributor() {
    override fun registerReferenceProviders(registrar: PsiReferenceRegistrar) {
        registrar.registerReferenceProvider(
            PlatformPatterns.psiElement().withLanguage(LyngLanguage),
            object : PsiReferenceProvider() {
                override fun getReferencesByElement(
                    element: PsiElement,
                    context: ProcessingContext
                ): Array<PsiReference> {
                    if (element.node.elementType == LyngTokenTypes.IDENTIFIER) {
                        val file = element.containingFile
                        val mini = LyngAstManager.getMiniAst(file)
                        if (mini != null) {
                            val offset = element.textRange.startOffset
                            val name = element.text ?: ""
                            if (DocLookupUtils.findDeclarationAt(mini, offset, name) != null) {
                                return PsiReference.EMPTY_ARRAY
                            }
                        }
                        return arrayOf(LyngPsiReference(element))
                    }
                    return PsiReference.EMPTY_ARRAY
                }
            }
        )
    }
}
