/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Basic test to ensure markdown is actually rendered by the ESM `marked` import
 */
import kotlin.test.Test
import kotlin.test.assertTrue

class MarkdownRenderTest {
    @Test
    fun rendersHeading() {
        val html = renderMarkdown("# Hello")
        assertTrue(html.contains("<h1", ignoreCase = true), "Expected <h1> in rendered HTML, got: $html")
        assertTrue(html.contains("Hello"), "Rendered HTML should contain the heading text")
    }
}
