/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

/**
 * Expect/actual portable scope frame pool. Used only when [PerfFlags.SCOPE_POOL] is true.
 * Provides per-thread pooling on JVM, Android, and Native; global pooling on JS and Wasm.
 */
expect object ScopePool {
    fun borrow(parent: Scope, args: Arguments, pos: Pos, thisObj: Obj): Scope
    fun release(scope: Scope)
}
