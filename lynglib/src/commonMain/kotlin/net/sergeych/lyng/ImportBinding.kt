/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

sealed class ImportBindingSource {
    data class Module(val name: String, val pos: Pos) : ImportBindingSource()
    object Root : ImportBindingSource()
    object Seed : ImportBindingSource()
}

data class ImportBinding(
    val symbol: String,
    val source: ImportBindingSource,
)
