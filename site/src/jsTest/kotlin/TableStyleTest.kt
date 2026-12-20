/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Test that markdown tables are rendered with Bootstrap `.table` class
 */
import kotlin.test.Test
import kotlin.test.assertTrue

class TableStyleTest {
    @Test
    fun tablesGetBootstrapClass() {
        val md = """
            |Col A|Col B|
            |-----|-----|
            |  1  |  2  |
        """.trimMargin()
        val html = renderMarkdown(md)
        assertTrue(html.contains("<table", ignoreCase = true), "Rendered HTML should contain a <table> tag. Got: $html")
        assertTrue(html.contains("class=\"table\"") || html.contains("class=\"table ") || html.contains(" class=\"table\""),
            "Rendered <table> should have Bootstrap 'table' class. Got: $html")
    }
}
