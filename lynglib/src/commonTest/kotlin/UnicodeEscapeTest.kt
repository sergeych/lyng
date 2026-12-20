/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.*
import net.sergeych.lyng.obj.ObjChar
import net.sergeych.lyng.obj.ObjString
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class UnicodeEscapeTest {
    @Test
    fun parserDecodesUnicodeEscapeInStringLiteral() {
        val token = parseLyng("\"\\u263A\"".toSource()).first()
        assertEquals(Token.Type.STRING, token.type)
        assertEquals("☺", token.value)
    }

    @Test
    fun parserDecodesUnicodeEscapeInBacktickStringLiteral() {
        val token = parseLyng("`\\u263A`".toSource()).first()
        assertEquals(Token.Type.STRING, token.type)
        assertEquals("☺", token.value)
    }

    @Test
    fun parserDecodesUnicodeEscapeInCharLiteral() {
        val token = parseLyng("'\\u263A'".toSource()).first()
        assertEquals(Token.Type.CHAR, token.type)
        assertEquals("☺", token.value)
    }

    @Test
    fun parserRejectsMalformedUnicodeEscapeInStringLiteral() {
        assertFailsWith<ScriptError> {
            parseLyng("\"\\u12G4\"".toSource())
        }
    }

    @Test
    fun parserRejectsShortUnicodeEscapeInCharLiteral() {
        assertFailsWith<ScriptError> {
            parseLyng("'\\u12'".toSource())
        }
    }

    @Test
    fun evalDecodesUnicodeEscapes() = runTest {
        assertEquals(ObjString("☺"), eval("\"\\u263A\""))
        assertEquals(ObjString("☺"), eval("`\\u263A`"))
        assertEquals(ObjChar('☺'), eval("'\\u263A'"))
    }
}
