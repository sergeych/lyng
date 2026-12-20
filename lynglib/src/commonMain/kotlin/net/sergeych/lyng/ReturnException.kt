/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
 
package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj
import net.sergeych.lyng.obj.ObjVoid

/**
 * Exception used to implement `return` statement.
 * It carries the return value and an optional label for non-local returns.
 */
class ReturnException(
    val result: Obj = ObjVoid,
    val label: String? = null
) : RuntimeException()
