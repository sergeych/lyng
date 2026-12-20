/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.console

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class JvmConsoleKeyDecoderTest {

    private fun decode(vararg bytes: Int): ConsoleEvent.KeyDown {
        var index = 1
        return JvmConsoleKeyDecoder.decode(bytes[0]) { _ ->
            if (index >= bytes.size) null else bytes[index++]
        }
    }

    @Test
    fun decodesArrowLeft() {
        val ev = decode(27, '['.code, 'D'.code)
        assertEquals("ArrowLeft", ev.key)
        assertFalse(ev.ctrl)
        assertFalse(ev.alt)
        assertFalse(ev.shift)
    }

    @Test
    fun decodesCtrlArrowRightModifier() {
        val ev = decode(27, '['.code, '1'.code, ';'.code, '5'.code, 'C'.code)
        assertEquals("ArrowRight", ev.key)
        assertTrue(ev.ctrl)
        assertFalse(ev.alt)
        assertFalse(ev.shift)
    }

    @Test
    fun decodesAltCharacter() {
        val ev = decode(27, 'x'.code)
        assertEquals("x", ev.key)
        assertTrue(ev.alt)
        assertFalse(ev.ctrl)
    }
}
