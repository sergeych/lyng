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

class ValReassignRegressionTest {

    @Test
    fun reassign_ctor_param_field_should_work() = runTest {
        eval(
            """
            class Wallet(var balance: Int = 0) {
                fun add(amount: Int) {
                    balance += amount
                }
                fun transfer(amount: Int) {
                    val balance = 0
                    add(amount)
                }
                fun get() { balance }
            }
            val w = Wallet()
            w.transfer(1)
            assertEquals(1, w.get())
            """.trimIndent()
        )
    }

    @Test
    fun reassign_field_should_not_see_caller_locals() = runTest {
        eval(
            """
            class Wallet(var balance: Int = 0) {
                fun add(amount: Int) { balance += amount }
                fun get() { balance }
            }
            fun doTransfer(w: Wallet, amount: Int) {
                val balance = 0
                w.add(amount)
            }
            val w = Wallet()
            doTransfer(w, 2)
            assertEquals(2, w.get())
            """.trimIndent()
        )
    }

    @Test
    fun reassign_field_should_not_see_caller_param() = runTest {
        eval(
            """
            class Wallet(var balance: Int = 0) {
                fun add(amount: Int) { balance += amount }
                fun get() { balance }
            }
            fun doTransfer(balance: Int, w: Wallet, amount: Int) {
                w.add(amount)
            }
            val w = Wallet()
            doTransfer(0, w, 3)
            assertEquals(3, w.get())
            """.trimIndent()
        )
    }

    @Test
    fun reassign_field_should_not_see_block_local() = runTest {
        eval(
            """
            class Wallet(var balance: Int = 0) {
                fun add(amount: Int) { balance += amount }
                fun get() { balance }
            }
            val w = Wallet()
            run {
                val balance = 0
                w.add(4)
            }
            assertEquals(4, w.get())
            """.trimIndent()
        )
    }
}
