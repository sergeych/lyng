/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng.bytecode

data class ForcedLocalSlotInfo(
    val index: Int,
    val isMutable: Boolean,
    val isDelegated: Boolean,
)
