/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.matrix

import net.sergeych.lyng.obj.ObjReal

internal fun formatMatrixValue(value: Double): String {
    if (value.isFinite()) {
        val asLong = value.toLong()
        if (asLong.toDouble() == value) {
            return asLong.toString()
        }
    }
    return ObjReal.of(value).toString()
}
