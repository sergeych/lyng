/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.process

import kotlinx.coroutines.flow.Flow
import net.sergeych.lyngio.process.security.ProcessAccessOp
import net.sergeych.lyngio.process.security.ProcessAccessPolicy

/**
 * Common signals for process control.
 */
enum class ProcessSignal {
    SIGINT, SIGTERM, SIGKILL
}

/**
 * Multiplatform process representation.
 */
interface LyngProcess {
    /**
     * Standard output stream as a flow of strings (lines).
     */
    val stdout: Flow<String>

    /**
     * Standard error stream as a flow of strings (lines).
     */
    val stderr: Flow<String>

    /**
     * Send a signal to the process.
     * Throws exception if signals are not supported on the platform or for this process.
     */
    suspend fun sendSignal(signal: ProcessSignal)

    /**
     * Wait for the process to exit and return the exit code.
     */
    suspend fun waitFor(): Int

    /**
     * Forcefully terminate the process.
     */
    fun destroy()
}

/**
 * Interface for running processes.
 */
interface LyngProcessRunner {
    /**
     * Execute a process with the given executable and arguments.
     */
    suspend fun execute(executable: String, args: List<String>): LyngProcess

    /**
     * Execute a command via the platform's default shell.
     */
    suspend fun shell(command: String): LyngProcess
}

/**
 * Secured implementation of [LyngProcessRunner] that checks against a [ProcessAccessPolicy].
 */
class SecuredLyngProcessRunner(
    private val runner: LyngProcessRunner,
    private val policy: ProcessAccessPolicy
) : LyngProcessRunner {
    override suspend fun execute(executable: String, args: List<String>): LyngProcess {
        policy.require(ProcessAccessOp.Execute(executable, args))
        return runner.execute(executable, args)
    }

    override suspend fun shell(command: String): LyngProcess {
        policy.require(ProcessAccessOp.Shell(command))
        return runner.shell(command)
    }
}
