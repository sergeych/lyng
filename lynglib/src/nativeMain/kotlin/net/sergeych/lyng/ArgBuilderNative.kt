/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

actual object ArgBuilderProvider {
    actual fun acquire(): ArgsBuilder = NativeArgsBuilder()
}

private class NativeArgsBuilder : ArgsBuilder {
    private var buf: MutableList<Obj> = ArrayList()

    override fun reset(expectedSize: Int) {
        buf = ArrayList(expectedSize.coerceAtLeast(0))
    }

    override fun add(v: Obj) { buf.add(v) }
    override fun addAll(vs: List<Obj>) { if (vs.isNotEmpty()) buf.addAll(vs) }
    override fun build(tailBlockMode: Boolean): Arguments = Arguments(buf.toList(), tailBlockMode)
    override fun release() { /* no-op */ }
}
