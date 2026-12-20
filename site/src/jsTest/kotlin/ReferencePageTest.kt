/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Tests for Reference page rendering helpers
 */
import kotlin.test.Test
import kotlin.test.assertTrue

class ReferencePageTest {
    @Test
    fun rendersReferenceListWithLinks() {
        val docs = listOf(
            "docs/Iterator.md",
            "docs/guides/perf_guide.md"
        )
        val html = renderReferenceListHtml(docs)

        // Basic structure
        assertTrue(html.contains("<ul", ignoreCase = true), "Expected <ul> in reference list HTML: $html")

        // Contains links to the docs routes
        assertTrue(html.contains("href=\"#/docs/Iterator.md\""), "Should link to #/docs/Iterator.md: $html")
        assertTrue(html.contains("Iterator.md"), "Should display file name Iterator.md: $html")

        // Nested path should display directory info
        assertTrue(html.contains("guides"), "Should include directory name for nested docs: $html")

        // Chevron icon present
        assertTrue(html.contains("bi-chevron-right"), "Should include chevron icon class: $html")
    }
}
