/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

import net.sergeych.lyng.Scope
import net.sergeych.lyng.miniast.addPropertyDoc
import net.sergeych.lyng.miniast.type

class ObjChar(val value: Char): Obj() {

    override val objClass: ObjClass get() = type

    override suspend fun compareTo(scope: Scope, other: Obj): Int =
        (other as? ObjChar)?.let { value.compareTo(it.value) } ?: -1

    override fun toString(): String = value.toString()

    override suspend fun inspect(scope: Scope): String = "'$value'"

    override fun hashCode(): Int {
        return value.hashCode()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false

        other as ObjChar

        return value == other.value
    }

    companion object {
        val type = ObjClass("Char").apply {
            addPropertyDoc(
                name = "code",
                doc = "Unicode code point (UTF-16 code unit) of this character.",
                type = type("lyng.Int"),
                moduleName = "lyng.stdlib",
                getter = { ObjInt((this.thisObj as ObjChar).value.code.toLong()) }
            )
            addFn("isDigit") {
                thisAs<ObjChar>().value.isDigit().toObj()
            }
            addFn("isSpace") {
                thisAs<ObjChar>().value.isWhitespace().toObj()
            }
        }
    }
}