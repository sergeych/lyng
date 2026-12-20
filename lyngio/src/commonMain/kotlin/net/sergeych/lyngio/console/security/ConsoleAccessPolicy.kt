/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.console.security

import net.sergeych.lyngio.fs.security.AccessContext
import net.sergeych.lyngio.fs.security.AccessDecision
import net.sergeych.lyngio.fs.security.Decision

/**
 * Primitive console operations for access control decisions.
 */
sealed interface ConsoleAccessOp {
    data class WriteText(val length: Int) : ConsoleAccessOp

    data object ReadEvents : ConsoleAccessOp

    data class SetRawMode(val enabled: Boolean) : ConsoleAccessOp
}

class ConsoleAccessDeniedException(
    val op: ConsoleAccessOp,
    val reasonDetail: String? = null,
) : IllegalStateException("Console access denied for $op" + (reasonDetail?.let { ": $it" } ?: ""))

/**
 * Policy interface that decides whether a specific console operation is allowed.
 */
interface ConsoleAccessPolicy {
    suspend fun check(op: ConsoleAccessOp, ctx: AccessContext = AccessContext()): AccessDecision

    suspend fun require(op: ConsoleAccessOp, ctx: AccessContext = AccessContext()) {
        val res = check(op, ctx)
        if (!res.isAllowed()) throw ConsoleAccessDeniedException(op, res.reason)
    }
}

object PermitAllConsoleAccessPolicy : ConsoleAccessPolicy {
    override suspend fun check(op: ConsoleAccessOp, ctx: AccessContext): AccessDecision =
        AccessDecision(Decision.Allow)
}
