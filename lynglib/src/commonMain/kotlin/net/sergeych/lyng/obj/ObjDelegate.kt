/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

//class ObjDelegateContext()
//
//class ObjDelegate(
//                  val getter: Statement,
//                  val setter: Statement = statement { raiseNotImplemented("setter is not implemented") }
//): Obj() {
//
//    override suspend fun assign(scope: Scope, other: Obj): Obj? {
//        setter.execute(scope.copy(Arguments(other)))
//        return other
//    }
//
//    companion object {
//        val type = object: ObjClass("Delegate") {
//            override suspend fun callOn(scope: Scope): Obj {
//                scope.raiseError("Delegate should not be constructed directly")
//            }
//        }.apply {
//
//        }
//    }
//
//}