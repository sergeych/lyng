/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

enum class AccessType(val isMutable: Boolean) {
    Val(false), Var(true),

    @Suppress("unused")
    Initialization(false)
}