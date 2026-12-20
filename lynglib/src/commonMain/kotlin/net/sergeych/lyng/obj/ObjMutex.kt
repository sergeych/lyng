/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import net.sergeych.lyng.Scope
import net.sergeych.lyng.miniast.ParamDoc
import net.sergeych.lyng.miniast.addFnDoc
import net.sergeych.lyng.miniast.type

class ObjMutex(val mutex: Mutex): Obj() {
    override val objClass get() = type

    companion object {
        val type = object: ObjClass("Mutex") {
            override suspend fun callOn(scope: Scope): Obj {
                return ObjMutex(Mutex())
            }
        }.apply {
            addFnDoc(
                name = "withLock",
                doc = "Run the given lambda while holding the mutex and return its result.",
                params = listOf(ParamDoc("action")),
                returns = type("lyng.Any"),
                moduleName = "lyng.stdlib"
            ) {
                val f = requiredArg<Obj>(0)
                // Execute user lambda directly in the current scope to preserve the active scope
                // ancestry across suspension points. The lambda still constructs a closure scope
                // on top of this frame, and parseLambdaExpression sets skipScopeCreation for its body.
                thisAs<ObjMutex>().mutex.withLock { call(f) }
            }
        }
    }
}
