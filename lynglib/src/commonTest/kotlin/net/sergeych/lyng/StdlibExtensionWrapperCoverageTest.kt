/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.miniast.BuiltinDocRegistry
import net.sergeych.lyng.stdlib_included.rootLyng
import kotlin.test.Test
import kotlin.test.assertTrue

class StdlibExtensionWrapperCoverageTest {
    @Test
    fun stdlibExtensionWrappersPresent() = runTest {
        val src = rootLyng
        val classNames = LinkedHashSet<String>()
        val classRe = Regex(
            "^\\s*(?:(?:abstract|override|closed|private|protected|static|open|extern)\\s+)*(?:fun|val|var)\\s+([A-Za-z_][A-Za-z0-9_]*)\\.",
            RegexOption.MULTILINE
        )
        classRe.findAll(src).forEach { m ->
            val name = m.groupValues.getOrNull(1)?.trim()
            if (!name.isNullOrEmpty()) classNames.add(name)
        }

        val scope = Script.newScope()
        val missing = mutableListOf<String>()
        for (className in classNames) {
            val members = BuiltinDocRegistry.extensionMemberNamesFor(className)
            for (member in members) {
                val callable = scope.get(extensionCallableName(className, member))
                val getter = scope.get(extensionPropertyGetterName(className, member))
                if (callable == null && getter == null) {
                    missing += "$className.$member"
                }
            }
        }

        assertTrue(missing.isEmpty(), "Missing stdlib extension wrappers: ${missing.sorted()}")
    }
}
