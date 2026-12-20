/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

import net.sergeych.bintools.toDump
import net.sergeych.lyng.Scope
import net.sergeych.lyng.miniast.addPropertyDoc
import net.sergeych.lyng.miniast.type
import net.sergeych.lynon.BitArray

class ObjBitBuffer(val bitArray: BitArray) : Obj() {

    override val objClass get() = type

    override suspend fun getAt(scope: Scope, index: Obj): Obj {
        return bitArray[index.toLong()].toObj()
    }

    companion object {
        val type = object: ObjClass("BitBuffer", ObjArray) {

        }.apply {
            addFn("toBuffer") {
                requireNoArgs()
                ObjBuffer(thisAs<ObjBitBuffer>().bitArray.asUByteArray())
            }
            addFn("toDump") {
                requireNoArgs()
                ObjString(
                    thisAs<ObjBitBuffer>().bitArray.asUByteArray().toDump()
                )
            }
            addPropertyDoc(
                name = "size",
                doc = "Size of the bit buffer in bits.",
                type = type("lyng.Int"),
                moduleName = "lyng.stdlib",
                getter = { thisAs<ObjBitBuffer>().bitArray.size.toObj() }
            )
            addPropertyDoc(
                name = "sizeInBytes",
                doc = "Size of the bit buffer in full bytes (rounded up).",
                type = type("lyng.Int"),
                moduleName = "lyng.stdlib",
                getter = { ObjInt((thisAs<ObjBitBuffer>().bitArray.size + 7) shr 3) }
            )
        }
    }
}