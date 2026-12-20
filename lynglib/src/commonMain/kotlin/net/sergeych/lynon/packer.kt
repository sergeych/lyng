/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lynon

import net.sergeych.lyng.Scope
import net.sergeych.lyng.serialization.ObjSerializationFormatClass
import net.sergeych.lyng.obj.*

// Most often used types:


object ObjLynonClass : ObjSerializationFormatClass("Lynon") {

    suspend fun encodeAny(scope: Scope, obj: Obj): ObjBitBuffer {
        val bout = MemoryBitOutput()
        val serializer = LynonEncoder(bout)
        serializer.encodeAny(scope, obj)
        return ObjBitBuffer(bout.toBitArray())
    }

    suspend fun decodeAny(scope: Scope, source: Obj): Obj {
        if (source !is ObjBitBuffer) throw Exception("Invalid source: $source")
        val bin = source.bitArray.toInput()
        val deserializer = LynonDecoder(bin)
        return deserializer.decodeAny(scope)
    }

    override suspend fun encodeValue(scope: Scope, value: Obj): Obj = encodeAny(scope, value)

    override suspend fun decodeValue(scope: Scope, encoded: Obj): Obj = decodeAny(scope, encoded)
}

/**
 * Encode any object into Lynon format. Note that it has a special
 * handling for void values, returning an empty byte array.
 *
 * This is the default behavior for encoding void values in Lynon format,
 * ensuring consistency with decoding behavior. It matches the [lynonDecodeAny]
 * behavior for handling void values.
 */
@Suppress("unused")
suspend fun lynonEncodeAny(scope: Scope, value: Obj): UByteArray =
    if (value == ObjVoid)
        ubyteArrayOf()
    else
        (ObjLynonClass.encodeAny(scope, value))
            .bitArray.asUByteArray()


/**
 * Decode any object from Lynon format. If the input is empty, returns ObjVoid.
 * This behavior is designed to handle cases where the input data might be incomplete
 * or intentionally left empty, indicating a void or null value and matches
 * the [lynonEncodeAny] behavior [ObjVoid].
 */
@Suppress("unused")
suspend fun lynonDecodeAny(scope: Scope, encoded: UByteArray): Obj =
    if (encoded.isEmpty())
        ObjVoid
    else
        ObjLynonClass.decodeAny(
        scope,
        ObjBitBuffer(
            BitArray(encoded, 8)
        )
    )
