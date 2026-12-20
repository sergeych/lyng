/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea.editor

import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiDocumentManager
import com.intellij.psi.PsiFile
import net.sergeych.lyng.idea.LyngLanguage
import net.sergeych.lyng.idea.settings.LyngFormatterSettings

/**
 * Smart Paste helper for Lyng. Not registered as EP yet to keep build stable across IDE SDKs.
 * Use `processOnPasteIfEnabled` from a CopyPastePreProcessor adapter once API signature is finalized.
 */
object LyngSmartPastePreProcessorHelper {
    fun processOnPasteIfEnabled(project: Project, file: PsiFile, editor: Editor, text: String): String {
        if (file.language != LyngLanguage) return text
        val settings = LyngFormatterSettings.getInstance(project)
        if (!settings.reindentPastedBlocks) return text
        PsiDocumentManager.getInstance(project).commitDocument(editor.document)
        return LyngPastePreProcessor.reindentForPaste(project, editor, file, text)
    }
}
