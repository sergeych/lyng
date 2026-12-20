/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlin.test.Test
import kotlin.test.assertEquals

class ScrollSpyTest {
    @Test
    fun emptyListReturnsZero() {
        assertEquals(0, activeIndexForTops(emptyList(), 80.0))
    }

    @Test
    fun selectsFirstWhenOnlyFirstIsAboveOffset() {
        val tops = listOf(20.0, 200.0, 800.0) // px from viewport top
        val idx = activeIndexForTops(tops, offsetPx = 80.0)
        assertEquals(0, idx) // 20 <= 80 (active), 200 > 80 (stops) -> index 0
    }

    @Test
    fun selectsLastHeadingAboveOffset() {
        val tops = listOf(-100.0, 50.0, 70.0)
        val idx = activeIndexForTops(tops, offsetPx = 80.0)
        assertEquals(2, idx) // all three are <= 80 -> last index 2
    }

    @Test
    fun stopsBeforeFirstBelowOffset() {
        val tops = listOf(-200.0, -50.0, 30.0, 150.0, 400.0)
        val idx = activeIndexForTops(tops, offsetPx = 80.0)
        assertEquals(2, idx) // 30 <= 80 is the last one; 150 > 80 -> index 2
    }
}
