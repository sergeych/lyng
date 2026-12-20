/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import net.sergeych.lyng.Script
import net.sergeych.lyng.obj.ObjInt
import kotlin.test.Test
import kotlin.test.assertEquals

class ImportTimeDelayJvmTest {

    @Test
    fun importingTimeKeepsIntDelayInMilliseconds() = runBlocking {
        val result = withTimeout(1_000) {
            Script.newScope().eval(
                """
                import lyng.time

                var completed = 0

                (1..3).map {
                    launch {
                        delay(50)
                    }
                }.forEach {
                    (it as Deferred).await()
                    completed += 1
                }

                completed
                """.trimIndent()
            )
        }

        assertEquals(3L, (result as ObjInt).value)
    }
}
