/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

data class Token(val value: String, val pos: Pos, val type: Type) {
    fun raiseSyntax(text: String): Nothing {
        throw ScriptError(pos, text)
    }

    val isComment: Boolean by lazy { type == Type.SINGLE_LINE_COMMENT || type == Type.MULTILINE_COMMENT }

    fun isId(text: String) =
        type == Type.ID && value == text


    @Suppress("unused")
    enum class Type {
        ID, INT, REAL, HEX, STRING, STRING2, REGEX,  CHAR,
        LPAREN, RPAREN, LBRACE, RBRACE, LBRACKET, RBRACKET, COMMA,
        SEMICOLON, COLON,
        PLUS, MINUS, STAR, SLASH, PERCENT,
        ASSIGN, PLUSASSIGN, MINUSASSIGN, STARASSIGN, SLASHASSIGN, PERCENTASSIGN, IFNULLASSIGN,
        PLUS2, MINUS2,
        IN, NOTIN, IS, NOTIS, BY, STEP, DOWNTO, DOWNUNTIL,
        EQ, NEQ, LT, LTE, GT, GTE, REF_EQ, REF_NEQ, MATCH, NOTMATCH,
        SHUTTLE,
        AND, BITAND, OR, BITOR, BITXOR, NOT, BITNOT, DOT, ARROW, EQARROW, QUESTION, COLONCOLON,
        SHL, SHR,
        SINGLE_LINE_COMMENT, MULTILINE_COMMENT,
        LABEL, ATLABEL, // label@ at@label
        // type-checking/casting
        AS, ASNULL, OBJECT,
        //PUBLIC, PROTECTED, INTERNAL, EXPORT, OPEN, INLINE, OVERRIDE, ABSTRACT, SEALED, EXTERNAL, VAL, VAR, CONST, TYPE, FUN, CLASS, INTERFACE, ENUM, OBJECT, TRAIT, THIS,
        ELLIPSIS, DOTDOT, DOTDOTLT,
        NEWLINE,
        EOF,
        NULL_COALESCE,
        ELVIS,
        NULL_COALESCE_INDEX,
        NULL_COALESCE_INVOKE,
        NULL_COALESCE_BLOCKINVOKE,
    }

    companion object {
//        fun eof(parser: Parser) = Token("", parser.currentPos, Type.EOF)
    }
}
