/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lynon

import kotlin.math.min

@Suppress("unused")
interface BitList: Comparable<BitList> {
    operator fun get(bitIndex: Long): Int
    operator fun set(bitIndex: Long,value: Int)
    val size: Long
    val indices: LongRange

    fun toInput(): BitInput = object : BitInput {
        private var index = 0L

        override fun getBitOrNull(): Int? =
            if( index < size) this@BitList[index++]
            else null
    }

    override fun compareTo(other: BitList): Int {
        val m = min(size, other.size)
        for( i in 0 ..< m) {
            val a = this[i]
            val b = other[i]
            when {
                a < b -> return -1
                a > b -> return 1
            }
        }
        if( size > other.size) return 1
        if( size < other.size) return -1
        return 0
    }

}

fun bitListOf(vararg bits: Int): BitList {
    return if( bits.size > 64) {
        BitArray.ofBits(*bits)
    }
    else
        TinyBits.of(*bits)
}

@Suppress("unused")
fun bitListOfSize(sizeInBits: Long): BitList {
    return if( sizeInBits > 64) {
        BitArray.withBitSize(sizeInBits)
    }
    else
        TinyBits()
}