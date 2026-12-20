/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.idea.navigation

import com.intellij.icons.AllIcons
import com.intellij.ide.IconProvider
import com.intellij.psi.PsiElement
import net.sergeych.lyng.idea.util.LyngAstManager
import net.sergeych.lyng.miniast.DocLookupUtils
import javax.swing.Icon

class LyngIconProvider : IconProvider() {
    override fun getIcon(element: PsiElement, flags: Int): Icon? {
        val file = element.containingFile ?: return null
        val mini = LyngAstManager.getMiniAst(file) ?: return null
        
        val info = DocLookupUtils.findDeclarationAt(mini, element.textRange.startOffset, element.text ?: "")
        if (info != null) {
            return when (info.second) {
                "Function" -> AllIcons.Nodes.Function
                "Class" -> AllIcons.Nodes.Class
                "Enum" -> AllIcons.Nodes.Enum
                "EnumConstant" -> AllIcons.Nodes.Enum
                "Variable" -> AllIcons.Nodes.Variable
                "Value" -> AllIcons.Nodes.Field
                "Parameter" -> AllIcons.Nodes.Parameter
                "Initializer" -> AllIcons.Nodes.Method
                else -> null
            }
        }
        return null
    }
}
