/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng.bytecode

enum class CaptureOwnerFrameKind { MODULE, LOCAL }

data class LambdaCaptureEntry(
    val ownerKind: CaptureOwnerFrameKind,
    val ownerScopeId: Int,
    val ownerSlotId: Int,
    val ownerName: String,
    val ownerIsMutable: Boolean,
    val ownerIsDelegated: Boolean,
)

data class BytecodeCaptureEntry(
    val ownerKind: CaptureOwnerFrameKind,
    val ownerScopeId: Int,
    val ownerSlotId: Int,
    val slotIndex: Int,
)
