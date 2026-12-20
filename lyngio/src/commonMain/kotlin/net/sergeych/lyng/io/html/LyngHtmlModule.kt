/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.io.html

import net.sergeych.lyng.ModuleScope
import net.sergeych.lyng.Scope
import net.sergeych.lyng.Source
import net.sergeych.lyng.pacman.ImportManager
import net.sergeych.lyngio.stdlib_included.htmlLyng

private const val HTML_MODULE_NAME = "lyng.io.html"

fun createHtmlModule(scope: Scope): Boolean = createHtmlModule(scope.importManager)

fun createHtml(scope: Scope): Boolean = createHtmlModule(scope)

fun createHtmlModule(manager: ImportManager): Boolean {
    if (manager.packageNames.contains(HTML_MODULE_NAME)) return false
    manager.addPackage(HTML_MODULE_NAME) { module ->
        buildHtmlModule(module)
    }
    return true
}

fun createHtml(manager: ImportManager): Boolean = createHtmlModule(manager)

private suspend fun buildHtmlModule(module: ModuleScope) {
    module.eval(Source(HTML_MODULE_NAME, htmlLyng))
}
