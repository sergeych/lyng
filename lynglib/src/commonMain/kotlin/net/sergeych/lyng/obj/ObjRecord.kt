/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj
import net.sergeych.lyng.DeclAnnotation
import net.sergeych.lyng.Scope
import net.sergeych.lyng.Visibility

/**
 * Record to store object with access rules, e.g. [isMutable] and access level [visibility].
 */
data class ObjRecord(
    var value: Obj,
    val isMutable: Boolean,
    val visibility: Visibility = Visibility.Public,
    val writeVisibility: Visibility? = null,
    /** If non-null, denotes the class that declared this member (field/method). */
    val declaringClass: ObjClass? = null,
    var importedFrom: Scope? = null,
    val isTransient: Boolean = false,
    val type: Type = Type.Other,
    val isAbstract: Boolean = false,
    val isClosed: Boolean = false,
    val isOverride: Boolean = false,
    var delegate: Obj? = null,
    /** The receiver object to resolve this member against (for instance fields/methods). */
    var receiver: Obj? = null,
    val callSignature: net.sergeych.lyng.CallSignature? = null,
    val typeDecl: net.sergeych.lyng.TypeDecl? = null,
    val annotations: List<DeclAnnotation> = emptyList(),
    val memberName: String? = null,
    val fieldId: Int? = null,
    val methodId: Int? = null,
) {
    val effectiveWriteVisibility: Visibility get() = writeVisibility ?: visibility
    enum class Type(val comparable: Boolean = false,val serializable: Boolean = false) {
        Field(true, true),
        @Suppress("unused")
        Fun,
        @Suppress("unused")
        ConstructorField(true, true),
        Argument(true, true),
        @Suppress("unused")
        Class,
        Enum,
        Property,
        Delegated,
        Other;

        val isArgument get() = this == Argument
    }
    @Suppress("unused")
    fun qualifiedName(name: String): String =
        "${importedFrom?.packageName ?: "anonymous"}.$name"
}
