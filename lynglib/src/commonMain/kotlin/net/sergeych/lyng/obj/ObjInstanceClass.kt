/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

import net.sergeych.lyng.Arguments
import net.sergeych.lyng.Scope
import net.sergeych.lynon.LynonDecoder
import net.sergeych.lynon.LynonType

/**
 * Special variant of [ObjClass] to be used in [ObjInstance], e.g. for Lyng compiled classes
 */
class ObjInstanceClass(val name: String, vararg parents: ObjClass) : ObjClass(name, *parents) {

    override suspend fun deserialize(scope: Scope, decoder: LynonDecoder, lynonType: LynonType?): Obj {
        val serializedArgs = decoder.decodeAnyList(scope)
        val meta = constructorMeta ?: scope.raiseError("no constructor meta for $name")
        val nonTransientCount = meta.params.count { !it.isTransient }
        if (serializedArgs.size != nonTransientCount)
            scope.raiseIllegalArgument("constructor $name expects $nonTransientCount non-transient arguments, but serialized version has ${serializedArgs.size}")
        
        var sIdx = 0
        val namedArgs = mutableMapOf<String, Obj>()
        for (p in meta.params) {
            if (!p.isTransient) {
                namedArgs[p.name] = serializedArgs[sIdx++]
            } else if (p.defaultValue == null) {
                // If transient parameter has no default value, we use ObjNull to avoid "too few arguments" error
                namedArgs[p.name] = ObjNull
            }
        }
        // Using named arguments allows the constructor to apply default values for transient parameters
        val newArgs = Arguments(list = emptyList<Obj>(), named = namedArgs)
        val instance = createInstance(scope.createChildScope(args = newArgs))
        initializeInstance(instance, newArgs, runConstructors = false)
        return instance.apply {
            deserializeStateVars(scope, decoder)
            invokeInstanceMethod(scope, "onDeserialized") { ObjVoid }
        }
    }

    init {
    }

}