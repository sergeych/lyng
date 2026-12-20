/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class RandomModuleTest {
    @Test
    fun seededRandomMustBeObj() = runTest {
        eval("""
            val rng = Random.seeded(12345)

            assert(rng is SeededRandom)
            assertEquals(SeededRandom, rng::class)
        """.trimIndent())
    }
}
