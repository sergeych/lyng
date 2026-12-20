/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj
import net.sergeych.lyng.obj.ObjProperty

class ClassInstanceInitDeclStatement(
    val initStatement: Statement,
    override val pos: Pos,
) : Statement() {
    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "class instance init declaration")
    }
}

class ClassInstanceFieldDeclStatement(
    val name: String,
    val isMutable: Boolean,
    val visibility: Visibility,
    val writeVisibility: Visibility?,
    val typeDecl: TypeDecl?,
    val isAbstract: Boolean,
    val isClosed: Boolean,
    val isOverride: Boolean,
    val isTransient: Boolean,
    val annotationSpecs: List<ParsedDeclAnnotation> = emptyList(),
    val fieldId: Int?,
    val initStatement: Statement?,
    override val pos: Pos,
) : Statement() {
    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "class instance field declaration")
    }
}

class ClassInstancePropertyDeclStatement(
    val name: String,
    val isMutable: Boolean,
    val visibility: Visibility,
    val writeVisibility: Visibility?,
    val isAbstract: Boolean,
    val isClosed: Boolean,
    val isOverride: Boolean,
    val isTransient: Boolean,
    val annotationSpecs: List<ParsedDeclAnnotation> = emptyList(),
    val prop: ObjProperty,
    val methodId: Int?,
    val initStatement: Statement?,
    override val pos: Pos,
) : Statement() {
    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "class instance property declaration")
    }
}

class ClassInstanceDelegatedDeclStatement(
    val name: String,
    val isMutable: Boolean,
    val visibility: Visibility,
    val writeVisibility: Visibility?,
    val isAbstract: Boolean,
    val isClosed: Boolean,
    val isOverride: Boolean,
    val isTransient: Boolean,
    val annotationSpecs: List<ParsedDeclAnnotation> = emptyList(),
    val methodId: Int?,
    val initStatement: Statement?,
    override val pos: Pos,
) : Statement() {
    override suspend fun execute(scope: Scope): Obj {
        return bytecodeOnly(scope, "class instance delegated declaration")
    }
}
