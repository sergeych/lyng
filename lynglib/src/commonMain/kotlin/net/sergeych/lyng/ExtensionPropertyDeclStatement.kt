/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj
import net.sergeych.lyng.obj.ObjProperty

class ExtensionPropertyDeclStatement(
    val extTypeName: String,
    val property: ObjProperty,
    val visibility: Visibility,
    val setterVisibility: Visibility?,
    val getterTypeDecl: TypeDecl?,
    val setterTypeDecl: TypeDecl?,
    private val startPos: Pos,
) : Statement() {
    override val pos: Pos = startPos

    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "extension property declaration")
    }
}
