/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.ws.security

import net.sergeych.lyngio.fs.security.AccessContext
import net.sergeych.lyngio.fs.security.AccessDecision
import net.sergeych.lyngio.fs.security.Decision

sealed interface WsAccessOp {
    data class Connect(val url: String) : WsAccessOp
    data class Send(val url: String, val bytes: Int, val isText: Boolean) : WsAccessOp
    data class Receive(val url: String) : WsAccessOp
}

class WsAccessDeniedException(
    val op: WsAccessOp,
    val reasonDetail: String? = null,
) : IllegalStateException("WebSocket access denied for $op" + (reasonDetail?.let { ": $it" } ?: ""))

interface WsAccessPolicy {
    suspend fun check(op: WsAccessOp, ctx: AccessContext = AccessContext()): AccessDecision

    suspend fun require(op: WsAccessOp, ctx: AccessContext = AccessContext()) {
        val res = check(op, ctx)
        if (!res.isAllowed()) throw WsAccessDeniedException(op, res.reason)
    }
}

object PermitAllWsAccessPolicy : WsAccessPolicy {
    override suspend fun check(op: WsAccessOp, ctx: AccessContext): AccessDecision =
        AccessDecision(Decision.Allow)
}
