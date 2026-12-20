/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.net.security

import net.sergeych.lyngio.fs.security.AccessContext
import net.sergeych.lyngio.fs.security.AccessDecision
import net.sergeych.lyngio.fs.security.Decision

sealed interface NetAccessOp {
    data class Resolve(val host: String, val port: Int) : NetAccessOp
    data class TcpConnect(val host: String, val port: Int) : NetAccessOp
    data class TcpListen(val host: String?, val port: Int, val backlog: Int) : NetAccessOp
    data class UdpBind(val host: String?, val port: Int) : NetAccessOp
}

class NetAccessDeniedException(
    val op: NetAccessOp,
    val reasonDetail: String? = null,
) : IllegalStateException("Network access denied for $op" + (reasonDetail?.let { ": $it" } ?: ""))

interface NetAccessPolicy {
    suspend fun check(op: NetAccessOp, ctx: AccessContext = AccessContext()): AccessDecision

    suspend fun require(op: NetAccessOp, ctx: AccessContext = AccessContext()) {
        val res = check(op, ctx)
        if (!res.isAllowed()) throw NetAccessDeniedException(op, res.reason)
    }
}

object PermitAllNetAccessPolicy : NetAccessPolicy {
    override suspend fun check(op: NetAccessOp, ctx: AccessContext): AccessDecision =
        AccessDecision(Decision.Allow)
}
