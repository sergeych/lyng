/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

enum class Visibility {
    Public, Protected, Private;//, Internal
    val isPublic by lazy { this == Public }
    @Suppress("unused")
    val isProtected by lazy { this == Protected }
}

/** MI-aware visibility check: whether [caller] can access a member declared in [decl] with [visibility]. */
fun canAccessMember(
    visibility: Visibility,
    decl: net.sergeych.lyng.obj.ObjClass?,
    caller: net.sergeych.lyng.obj.ObjClass?,
    name: String? = null
): Boolean {
    val res = when (visibility) {
        Visibility.Public -> true
        Visibility.Private -> (decl != null && caller === decl)
        Visibility.Protected -> when {
            decl == null -> false
            caller == null -> false
            caller === decl -> true
            caller.allParentsSet.contains(decl) -> true
            name != null && decl.allParentsSet.contains(caller) -> {
                // Ancestor can access protected member of its descendant if it also has this member
                // (i.e. it's an override of something the ancestor knows about)
                val existing = caller.getInstanceMemberOrNull(name, includeAbstract = true)
                existing != null && (existing.visibility == Visibility.Protected || existing.visibility == Visibility.Public)
            }
            else -> false
        }
    }
    return res
}