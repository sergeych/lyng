/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

interface BytecodeCallable {
    fun callOnFast(scope: Scope): Obj? = null
}

interface BytecodeArgCallable {
    fun callWithArgsFast(scope: Scope, args: Arguments): Obj? = null
}
