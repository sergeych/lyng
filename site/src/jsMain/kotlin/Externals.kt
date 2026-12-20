/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * External/JS interop declarations used across the site.
 */

// MathJax v3 global API (loaded via CDN in index.html)
external object MathJax {
    fun typesetPromise(elements: Array<dynamic> = definedExternally): dynamic
    fun typeset(elements: Array<dynamic> = definedExternally)
}

// Ensure MathJax loader is bundled (self-host): importing the ES5 CHTML bundle has side effects
@JsModule("mathjax/es5/tex-chtml.js")
@JsNonModule
external val mathjaxBundle: dynamic

// JS JSON parser binding (avoid inline js("JSON.parse(...)"))
external object JSON {
    fun parse(text: String): dynamic
}

// URL encoding helpers
external fun encodeURI(uri: String): String
external fun encodeURIComponent(s: String): String
external fun decodeURIComponent(s: String): String
