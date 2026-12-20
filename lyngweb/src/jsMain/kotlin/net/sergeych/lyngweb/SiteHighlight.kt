/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngweb

/**
 * Minimal HTML renderer for Lyng syntax highlighting, compatible with the site CSS.
 *
 * This object is kept in the legacy package `net.sergeych.site` to preserve
 * backward compatibility with existing imports and tests in dependent modules.
 * It renders spans with the `hl-*` classes used by the site (e.g., `hl-kw`,
 * `hl-id`, `hl-num`).
 */
object SiteHighlight {
    /**
     * Converts plain Lyng source [text] into HTML with `<span>` wrappers using
     * site-compatible `hl-*` classes. This uses the merged highlighter that
     * overlays declaration/parameter roles on top of token highlighting so
     * functions, variables, classes, and params get distinct styles.
     */
    fun renderHtml(text: String): String = applyLyngHighlightToText(text)

    /**
     * Suspend variant that uses Mini-AST for precise declaration/param/type ranges
     * when possible, with a graceful fallback to token+overlay highlighter.
     */
    suspend fun renderHtmlAsync(text: String): String = applyLyngHighlightToTextAst(text)
}