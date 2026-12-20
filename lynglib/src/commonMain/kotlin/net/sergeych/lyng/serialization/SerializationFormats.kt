/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.serialization

import net.sergeych.lyng.ModuleScope
import net.sergeych.lyng.Scope
import net.sergeych.lyng.miniast.addConstDoc
import net.sergeych.lyng.miniast.type
import net.sergeych.lyng.obj.Obj
import net.sergeych.lyng.obj.ObjClass
import net.sergeych.lyng.requireOnlyArg
import net.sergeych.lyng.requireScope

abstract class ObjSerializationFormatClass(
    className: String
) : ObjClass(className) {

    abstract suspend fun encodeValue(scope: Scope, value: Obj): Obj

    abstract suspend fun decodeValue(scope: Scope, encoded: Obj): Obj

    init {
        addClassFn("encode") {
            encodeValue(requireScope(), requireOnlyArg())
        }
        addClassFn("decode") {
            decodeValue(requireScope(), requireOnlyArg())
        }
    }
}

suspend fun ModuleScope.bindSerializationFormat(
    format: ObjSerializationFormatClass,
    exportName: String = format.className,
    doc: String = "${format.className} serialization format."
): ObjSerializationFormatClass {
    addConstDoc(
        name = exportName,
        value = format,
        doc = doc,
        type = type("lyng.Class")
    )
    return format
}
