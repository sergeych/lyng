/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj
import net.sergeych.lyng.obj.ObjClass

class VarDeclStatement(
    val name: String,
    val isMutable: Boolean,
    val visibility: Visibility,
    val actualExtern: Boolean,
    val initializer: Statement?,
    val isTransient: Boolean,
    val typeDecl: TypeDecl?,
    val slotIndex: Int?,
    val scopeId: Int?,
    private val startPos: Pos,
    val initializerObjClass: ObjClass? = null,
) : Statement() {
    override val pos: Pos = startPos

    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "var declaration")
    }
}
