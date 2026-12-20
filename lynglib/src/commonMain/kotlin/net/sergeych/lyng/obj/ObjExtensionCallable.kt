/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

import net.sergeych.lyng.Arguments
import net.sergeych.lyng.Scope

class ObjExtensionMethodCallable(
    private val name: String,
    private val target: Obj,
    private val declaringClass: ObjClass? = null
) : Obj() {
    override suspend fun callOn(scope: Scope): Obj {
        val args = scope.args
        if (args.isEmpty()) scope.raiseError("extension call $name requires receiver")
        val receiver = args.first()
        val rest = if (args.size <= 1) {
            Arguments.EMPTY
        } else {
            Arguments(args.list.subList(1, args.size), args.tailBlockMode, args.named)
        }
        return target.invoke(scope, receiver, rest, declaringClass)
    }
}

class ObjExtensionPropertyGetterCallable(
    private val name: String,
    private val property: ObjProperty,
    private val declaringClass: ObjClass? = null
) : Obj() {
    override suspend fun callOn(scope: Scope): Obj {
        val args = scope.args
        if (args.isEmpty()) scope.raiseError("extension property $name requires receiver")
        val receiver = args.first()
        if (args.size > 1) scope.raiseError("extension property $name getter takes no arguments")
        return property.callGetter(scope, receiver, declaringClass)
    }
}

class ObjExtensionPropertySetterCallable(
    private val name: String,
    private val property: ObjProperty,
    private val declaringClass: ObjClass? = null
) : Obj() {
    override suspend fun callOn(scope: Scope): Obj {
        val args = scope.args
        if (args.size < 2) scope.raiseError("extension property $name setter requires value")
        val receiver = args[0]
        val value = args[1]
        property.callSetter(scope, receiver, value, declaringClass)
        return ObjVoid
    }
}
