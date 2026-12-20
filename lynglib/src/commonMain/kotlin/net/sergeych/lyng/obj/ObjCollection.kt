/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

/**
 * Collection is an iterator with `size`
 */
val ObjCollection = ObjClass("Collection", ObjIterable).apply {
    addProperty("size", isAbstract = true)
}

