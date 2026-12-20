/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 */

package net.sergeych.lyng

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.obj.ObjString
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class VariadicParameterTypingTest {
    @Test
    fun typedVariadicParameterIsAListInsideFunctionBody() = runTest {
        val result = Script.newScope().eval(
            """
            fun join(prefix: String, values: Int...): String =
                prefix + values.joinToString(",")

            fun sum(values: Int...): Int {
                var result = 0
                for (value in values) result += value
                return result
            }

            join("n=", 1, 2, 3) + "|" + sum(4, 5, 6)
            """.trimIndent()
        ) as ObjString

        assertEquals("n=1,2,3|15", result.value)
    }

    @Test
    fun variadicMetadataKeepsElementTypeInEllipsisSignature() = runTest {
        val metadata = Compiler.resolveFunctionMetadata(
            Source("variadic-metadata", "fun join(values: Int...): String = values.joinToString(\",\")"),
            Script.defaultImportManager,
        ).single()

        val parameter = metadata.parameters.single()
        assertEquals("Int", (parameter.type as TypeDecl.Simple).name)
        val signatureType = assertIs<TypeDecl.Ellipsis>(metadata.functionType.params.single())
        assertEquals("Int", (signatureType.elementType as TypeDecl.Simple).name)
    }
}
