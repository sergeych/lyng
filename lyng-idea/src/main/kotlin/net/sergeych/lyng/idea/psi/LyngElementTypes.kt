/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.idea.psi

import com.intellij.psi.tree.IElementType
import net.sergeych.lyng.idea.LyngLanguage

object LyngElementTypes {
    val NAME_IDENTIFIER = IElementType("NAME_IDENTIFIER", LyngLanguage)
    val PARAMETER_NAME = IElementType("PARAMETER_NAME", LyngLanguage)
    val ENUM_CONSTANT_NAME = IElementType("ENUM_CONSTANT_NAME", LyngLanguage)
}
