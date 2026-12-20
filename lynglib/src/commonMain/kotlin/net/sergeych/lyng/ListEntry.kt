/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.ObjRef

sealed class ListEntry {
    data class Element(val ref: ObjRef) : ListEntry()

    data class Spread(val ref: ObjRef) : ListEntry()
}