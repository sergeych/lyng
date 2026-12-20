/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng.obj

import net.sergeych.lyng.Scope
import net.sergeych.lyng.ScopeBridge
import net.sergeych.lyng.ScopeFacade
import net.sergeych.lyng.Statement

class ObjExternCallable private constructor(
    private val target: Obj?,
    private val fn: (suspend ScopeFacade.() -> Obj)?
) : Obj() {

    override val objClass: ObjClass
        get() = Statement.type

    override suspend fun callOn(scope: Scope): Obj {
        val facade = ScopeBridge(scope)
        return when {
            fn != null -> facade.fn()
            target != null -> target.callOn(scope)
            else -> ObjVoid
        }
    }

    override fun toString(): String = "ExternCallable@${hashCode()}"

    companion object {
        fun wrap(target: Obj): ObjExternCallable = ObjExternCallable(target, null)
        fun fromBridge(fn: suspend ScopeFacade.() -> Obj): ObjExternCallable = ObjExternCallable(null, fn)
    }
}
