/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.eval
import kotlin.test.Test

class StdlibWasmSmokeTest {
    @Test
    fun stdlibIterableExtensionsSmoke() = runTest {
        eval(
            """
            assertEquals(6, [1,2,3].sum())
            assertEquals([2,4,6], [1,2,3].map { it * 2 })
            assertEquals([1,2,2,3,3,4], [1,2,3].flatMap { [it, it+1] })
            """.trimIndent()
        )
    }
}
