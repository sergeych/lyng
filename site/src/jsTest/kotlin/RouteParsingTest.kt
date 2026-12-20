/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Tests for route/anchor parsing utilities to support TOC navigation.
 */
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class RouteParsingTest {
    @Test
    fun stripFragmentRemovesAnchor() {
        assertEquals("docs/Iterator.md", stripFragment("docs/Iterator.md#sec"))
        assertEquals("docs/Iterator.md", stripFragment("docs/Iterator.md"))
        assertEquals("docs/dir/file.md", stripFragment("docs/dir/file.md#x-y"))
    }

    @Test
    fun routeToPathDropsFragmentAndNormalizes() {
        assertEquals("docs/Iterator.md", routeToPath("docs/Iterator.md#part"))
        assertEquals("docs/Iterator.md", routeToPath("Iterator.md#part"))
        assertEquals("docs/guides/perf_guide.md", routeToPath("guides/perf_guide.md#toc"))
    }

    @Test
    fun anchorFromHashParsesSecondHash() {
        assertEquals("part", anchorFromHash("#/docs/Iterator.md#part"))
        assertEquals("sec-2", anchorFromHash("#/docs/g/it.md#sec-2"))
        assertNull(anchorFromHash("#/docs/Iterator.md"))
        assertNull(anchorFromHash("#just-a-frag"))
        assertNull(anchorFromHash("/not-a-hash"))
    }
}
