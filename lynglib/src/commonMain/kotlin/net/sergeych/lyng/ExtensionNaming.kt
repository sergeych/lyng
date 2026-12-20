/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

internal fun extensionCallableName(typeName: String, memberName: String): String {
    return "__ext__${sanitizeExtensionTypeName(typeName)}__${memberName}"
}

internal fun extensionPropertyGetterName(typeName: String, memberName: String): String {
    return "__ext_get__${sanitizeExtensionTypeName(typeName)}__${memberName}"
}

internal fun extensionPropertySetterName(typeName: String, memberName: String): String {
    return "__ext_set__${sanitizeExtensionTypeName(typeName)}__${memberName}"
}

private fun sanitizeExtensionTypeName(typeName: String): String {
    return typeName.replace('.', '_')
}
