/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng.bytecode

enum class SlotType(val code: Byte) {
    UNKNOWN(0),
    OBJ(1),
    INT(2),
    REAL(3),
    BOOL(4),
}
