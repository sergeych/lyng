/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

@file:JsModule("marked")
@file:JsNonModule
@file:Suppress("UnsafeCastFromDynamic")

package externals

// Kotlin/JS externals for the ESM `marked` package (v12+)
// Usage in Kotlin: `marked.parse(src)`
// JS equivalent: `import { marked } from 'marked'; marked.parse(src)`
external object marked {
    fun parse(src: String): String
}
