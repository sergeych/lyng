/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.resolution

import net.sergeych.lyng.Pos

enum class ScopeKind {
    MODULE,
    FUNCTION,
    BLOCK,
    CLASS
}

enum class SymbolKind {
    LOCAL,
    PARAM,
    FUNCTION,
    CLASS,
    ENUM,
    MEMBER
}

interface ResolutionSink {
    fun enterScope(kind: ScopeKind, pos: Pos, className: String? = null, bases: List<String> = emptyList()) {}
    fun exitScope(pos: Pos) {}
    fun declareClass(name: String, bases: List<String>, pos: Pos) {}
    fun declareSymbol(
        name: String,
        kind: SymbolKind,
        isMutable: Boolean,
        pos: Pos,
        isOverride: Boolean = false
    ) {}
    fun reference(name: String, pos: Pos) {}
    fun referenceMember(name: String, pos: Pos, qualifier: String? = null) {}
    fun referenceReflection(name: String, pos: Pos) {}
}
