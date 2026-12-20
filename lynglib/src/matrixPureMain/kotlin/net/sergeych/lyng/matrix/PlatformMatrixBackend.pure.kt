/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.matrix

internal actual object PlatformMatrixBackend {
    actual fun multiply(left: MatrixData, right: MatrixData): MatrixData =
        PureMatrixAlgorithms.multiply(left, right)

    actual fun inverse(matrix: MatrixData): MatrixData =
        PureMatrixAlgorithms.inverse(matrix)
}
