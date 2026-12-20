/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import net.sergeych.lyngio.process.security.PermitAllProcessAccessPolicy
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class JvmProcessTest {

    @Test
    fun testExecute() = runBlocking {
        val runner = getSystemProcessRunner()
        val secured = SecuredLyngProcessRunner(runner, PermitAllProcessAccessPolicy)
        
        val process = secured.execute("echo", listOf("hello", "world"))
        val output = process.stdout.toList()
        assertEquals(listOf("hello world"), output)
        assertEquals(0, process.waitFor())
    }

    @Test
    fun testShell() = runBlocking {
        val runner = getSystemProcessRunner()
        val secured = SecuredLyngProcessRunner(runner, PermitAllProcessAccessPolicy)
        
        val process = secured.shell("echo 'hello shell'")
        val output = process.stdout.toList()
        assertEquals(listOf("hello shell"), output)
        assertEquals(0, process.waitFor())
    }

    @Test
    fun testPlatformDetails() {
        val details = getPlatformDetails()
        assertTrue(details.name.isNotEmpty())
        assertTrue(isProcessSupported())
    }
}
