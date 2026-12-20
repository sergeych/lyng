/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

import net.sergeych.lyng.miniast.TypeGenericDoc
import net.sergeych.lyng.miniast.addFnDoc
import net.sergeych.lyng.miniast.type

/**
 * Iterator should provide lyng-level iterator functions:
 *
 * - hasNext()
 * - next()
 * - optional cancelIteration() that _may_ be called when iteration is performed
 *   only on the part of the iterable entity. Implement it when there are resources
 *   to be reclaimed on iteration interruption.
 */
val ObjIterator by lazy {
    ObjClass("Iterator").apply {
        // Base protocol methods; actual iterators override these.
        addFnDoc(
            name = "cancelIteration",
            doc = "Optional hint to stop iteration early and free resources.",
            returns = type("lyng.Void"),
            isOpen = true,
            moduleName = "lyng.stdlib"
        ) {
            ObjVoid
        }
        addFnDoc(
            name = "hasNext",
            doc = "Whether another element is available.",
            returns = type("lyng.Bool"),
            isOpen = true,
            moduleName = "lyng.stdlib"
        ) {
            raiseNotImplemented("hasNext() is not implemented")
        }
        addFnDoc(
            name = "next",
            doc = "Return the next element.",
            returns = type("lyng.Any"),
            isOpen = true,
            moduleName = "lyng.stdlib"
        ) {
            raiseNotImplemented("next() is not implemented")
        }
        // Helper to consume iterator into a list
        addFnDoc(
            name = "toList",
            doc = "Consume this iterator and collect elements into a list.",
            returns = TypeGenericDoc(type("lyng.List"), listOf(type("lyng.Any"))),
            moduleName = "lyng.stdlib"
        ) {
            val out = mutableListOf<Obj>()
            while (true) {
                val has = thisObj.invokeInstanceMethod(requireScope(), "hasNext").toBool()
                if (!has) break
                val v = thisObj.invokeInstanceMethod(requireScope(), "next")
                out += v
            }
            ObjList(out.toMutableList())
        }
    }
}
