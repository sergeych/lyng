/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.obj.ObjInt
import kotlin.test.Test
import kotlin.test.assertEquals

class DeclAnnotationIntrospectionTest {

    @Test
    fun classAnnotationQueriesExposeConstructorAndMemberAnnotations() = runTest {
        val scope = Scope()
        val result = scope.eval(
            """
            val suffix = "!"
            
            object Marker
            
            class Sample(
                @Transient @Tag(1, label: "ctor", extra: suffix) val x: Int
            ) {
                @Transient @DbDecodeWith(Marker)
                var y: Int = 10
            }
            
            val ctorAnnotations: ImmutableList<Map<String, Object>> = Sample.getConstructorAnnotations("x")
            val ctorTag: Map<String, Object> = ctorAnnotations[1]
            val ctorPositional: ImmutableList<Object> = ctorTag["positional"] as ImmutableList<Object>
            val ctorNamed: Map<String, Object> = ctorTag["named"] as Map<String, Object>
            assertEquals(2, ctorAnnotations.size)
            assertEquals("Transient", ctorAnnotations[0]["name"])
            assertEquals("Tag", ctorTag["name"])
            assertEquals(1, ctorPositional[0])
            assertEquals("ctor", ctorNamed["label"])
            assertEquals("!", ctorNamed["extra"])
            
            val memberAnnotations: ImmutableList<Map<String, Object>> = Sample.getMemberAnnotations("y")
            val memberDecodeWith: Map<String, Object> = memberAnnotations[1]
            val memberPositional: ImmutableList<Object> = memberDecodeWith["positional"] as ImmutableList<Object>
            assertEquals(2, memberAnnotations.size)
            assertEquals("Transient", memberAnnotations[0]["name"])
            assertEquals("DbDecodeWith", memberDecodeWith["name"])
            assertEquals(Marker, memberPositional[0])
            
            memberAnnotations.size + ctorAnnotations.size
            """.trimIndent()
        ) as ObjInt

        assertEquals(4L, result.value)
    }
}
