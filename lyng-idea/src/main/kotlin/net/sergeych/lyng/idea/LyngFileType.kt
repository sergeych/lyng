/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea

import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

object LyngFileType : LanguageFileType(LyngLanguage) {
    override fun getName(): String = "Lyng"
    override fun getDescription(): String = "Lyng language file"
    override fun getDefaultExtension(): String = "lyng"
    override fun getIcon(): Icon? = LyngIcons.FILE
}
