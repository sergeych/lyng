/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

internal actual fun objListBoundsViolationMessageOrNull(size: Int, index: Int): String? =
    if (index < 0 || index >= size) "Index $index out of bounds for length $size" else null
