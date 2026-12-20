/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.matrix

import org.jetbrains.kotlinx.multik.api.mk
import org.jetbrains.kotlinx.multik.api.ndarray
import org.jetbrains.kotlinx.multik.api.linalg.dot
import org.jetbrains.kotlinx.multik.api.linalg.inv
import org.jetbrains.kotlinx.multik.ndarray.data.get

internal actual object PlatformMatrixBackend {
    actual fun multiply(left: MatrixData, right: MatrixData): MatrixData {
        require(left.cols == right.rows) {
            "matrix multiplication shape mismatch: ${left.rows}x${left.cols} cannot multiply ${right.rows}x${right.cols}"
        }
        val leftArray = mk.ndarray(left.values, left.rows, left.cols)
        val rightArray = mk.ndarray(right.values, right.rows, right.cols)
        val product = leftArray dot rightArray
        return MatrixData(left.rows, right.cols, extract(product, left.rows, right.cols))
    }

    actual fun inverse(matrix: MatrixData): MatrixData {
        require(matrix.isSquare) { "matrix inverse requires a square matrix, got ${matrix.rows}x${matrix.cols}" }
        val source = mk.ndarray(matrix.values, matrix.rows, matrix.cols)
        val inverse = mk.linalg.inv(source)
        return MatrixData(matrix.rows, matrix.cols, extract(inverse, matrix.rows, matrix.cols))
    }

    private fun extract(array: org.jetbrains.kotlinx.multik.ndarray.data.D2Array<Double>, rows: Int, cols: Int): DoubleArray {
        val out = DoubleArray(rows * cols)
        for (row in 0 until rows) {
            for (col in 0 until cols) {
                out[row * cols + col] = array[row, col]
            }
        }
        return out
    }
}
