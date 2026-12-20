/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

/**
 * Helper factory for argument-building mutable lists.
 * Currently returns a fresh ArrayList with the requested initial capacity.
 * JVM-specific pooling/builder can be introduced later via expect/actual without
 * changing call sites that use [newArgMutableList].
 */
fun newArgMutableList(initialCapacity: Int): MutableList<Obj> = ArrayList(initialCapacity)
