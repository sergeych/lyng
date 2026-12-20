/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Tests for optional chaining assignment semantics (no-op on null receiver)
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.eval
import kotlin.test.Ignore
import kotlin.test.Test

class ScriptTest_OptionalAssign {

    @Test
    fun optionalFieldAssignIsNoOp() = runTest {
        eval(
            """
            class C { var x = 1 }
            var c: C? = null
            // should be no-op and not throw
            c?.x = 5
            assertEquals(null, c?.x)
            // non-null receiver should work as usual
            c = C()
            c?.x = 7
            assertEquals(7, c.x)
            """.trimIndent()
        )
    }

    @Test
    fun optionalIndexAssignIsNoOp() = runTest {
        eval(
            """
            var a: List<Int>? = null
            // should be no-op and not throw
            a?[0] = 42
            assertEquals(null, a?[0])
            // non-null receiver should work as usual
            a = [1,2,3]
            a?[1] = 99
            assertEquals(99, a[1])
            """.trimIndent()
        )
    }
}
