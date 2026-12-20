/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Test that markdown fenced code blocks render with `.code` class on <pre>
 */
import kotlin.test.Test
import kotlin.test.assertTrue

class CodeBlockStyleTest {
    @Test
    fun codeBlocksGetBootstrapClass() {
        val md = """
            ```kotlin
            println("Hi")
            ```
        """.trimIndent()
        val html = renderMarkdown(md)
        assertTrue(html.contains("<pre", ignoreCase = true), "Rendered HTML should contain a <pre> tag. Got: $html")
        val hasClass = html.contains("<pre class=\"code\"", ignoreCase = true) ||
                html.contains(" class=\"code ", ignoreCase = true) ||
                html.contains(" class=\"code\"", ignoreCase = true) ||
                Regex("""<pre[^>]*class=['"][^'"]*\bcode\b[^'"]*['"]""", RegexOption.IGNORE_CASE).containsMatchIn(html)
        assertTrue(hasClass, "<pre> should have 'code' class. Got: $html")
    }
}
