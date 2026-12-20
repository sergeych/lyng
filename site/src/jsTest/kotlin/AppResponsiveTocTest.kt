/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AppResponsiveTocTest {
    @Test
    fun tocIsCollapsedBelowLgBreakpoint() {
        assertFalse(isDesktopTocLayout(991))
    }

    @Test
    fun tocStaysDesktopAtLgBreakpointAndAbove() {
        assertTrue(isDesktopTocLayout(992))
        assertTrue(isDesktopTocLayout(1280))
    }
}
