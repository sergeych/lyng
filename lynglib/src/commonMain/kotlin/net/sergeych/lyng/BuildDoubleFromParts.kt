/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

//fun buildDoubleFromParts(
//    integerPart: Long,
//    decimalPart: Long,
//    exponent: Int
//): Double {
//    // Handle zero decimal case efficiently
//    val numDecimalDigits = if (decimalPart == 0L) 0 else decimalPart.toString().length
//
//    // Calculate decimal multiplier (10^-digits)
//    val decimalMultiplier = 10.0.pow(-numDecimalDigits)
//
//    // Combine integer and decimal parts
//    val baseValue = integerPart.toDouble() + decimalPart.toDouble() * decimalMultiplier
//
//    // Apply exponent
//    return baseValue * 10.0.pow(exponent)
//}