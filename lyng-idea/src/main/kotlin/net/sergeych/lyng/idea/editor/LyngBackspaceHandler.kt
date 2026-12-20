/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea.editor

import com.intellij.codeInsight.editorActions.BackspaceHandlerDelegate
import com.intellij.openapi.editor.Editor
import com.intellij.psi.PsiFile

/**
 * Backspace handler (currently inactive, not registered). Minimal stub to keep build green.
 * We will enable and implement smart behavior after API verification on the target IDE.
 */
class LyngBackspaceHandler : BackspaceHandlerDelegate() {
    override fun beforeCharDeleted(c: Char, file: PsiFile, editor: Editor) {
        // no-op
    }

    override fun charDeleted(c: Char, file: PsiFile, editor: Editor): Boolean {
        // no-op; let default behavior stand
        return false
    }
}
