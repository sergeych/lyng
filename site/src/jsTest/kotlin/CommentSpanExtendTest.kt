/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CommentSpanExtendTest {
    @Test
    fun singleLineCommentCoversTillEol() {
        val line = "// see the difference: apply changes this to newly created Point:"
        val md = """
            ```lyng
            $line
            ```
        """.trimIndent()

        val html = renderMarkdown(md)
        // Entire line must be inside the comment span
        assertTrue(html.contains("<span class=\"hl-cmt\">$line</span>"), "Comment should extend to EOL: $html")
        // There must be no stray tail like </span>nt: (regression case)
        assertFalse(html.contains("</span>nt:"), "No trailing tail should remain outside comment span: $html")
    }
}
