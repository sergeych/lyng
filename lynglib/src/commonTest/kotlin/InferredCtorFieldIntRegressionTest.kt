/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.eval
import kotlin.test.Test

class InferredCtorFieldIntRegressionTest {

    @Test
    fun inferredIntFieldsFromCtorParamsStayIntInsideTypedCalls() = runTest {
        eval(
            """
            class GameState(
                pieceId0: Int,
                nextId0: Int,
                next2Id0: Int,
                px0: Int,
                py0: Int,
            ) {
                var pieceId = pieceId0
                var nextId = nextId0
                var next2Id = next2Id0
                var rot = 0
                var px = px0
                var py = py0
                var score = 0
                var totalLines = 0
                var level = 1
                var running = true
                var gameOver = false
                var paused = false
            }

            fun canPlace(board: List<List<Int>>, boardW: Int, boardH: Int, pieceId: Int, rot: Int, px: Int, py: Int): Bool {
                true
            }

            val board: List<List<Int>> = []
            val boardW = 10
            val boardH = 20

            fun applyKeyInput(s: GameState, key: String) {
                if (key == "ArrowLeft") {
                    if (canPlace(board, boardW, boardH, s.pieceId, s.rot, s.px - 1, s.py) == true) s.px--
                }
            }

            val s = GameState(1, 2, 3, 4, 5)
            applyKeyInput(s, "ArrowLeft")
            assertEquals(3, s.px)
            """.trimIndent()
        )
    }
}
