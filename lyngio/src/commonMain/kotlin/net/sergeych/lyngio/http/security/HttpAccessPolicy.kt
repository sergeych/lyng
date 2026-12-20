/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.http.security

import net.sergeych.lyngio.fs.security.AccessContext
import net.sergeych.lyngio.fs.security.AccessDecision
import net.sergeych.lyngio.fs.security.Decision

sealed interface HttpAccessOp {
    data class Request(val method: String, val url: String) : HttpAccessOp
}

class HttpAccessDeniedException(
    val op: HttpAccessOp,
    val reasonDetail: String? = null,
) : IllegalStateException("HTTP access denied for $op" + (reasonDetail?.let { ": $it" } ?: ""))

interface HttpAccessPolicy {
    suspend fun check(op: HttpAccessOp, ctx: AccessContext = AccessContext()): AccessDecision

    suspend fun require(op: HttpAccessOp, ctx: AccessContext = AccessContext()) {
        val res = check(op, ctx)
        if (!res.isAllowed()) throw HttpAccessDeniedException(op, res.reason)
    }
}

object PermitAllHttpAccessPolicy : HttpAccessPolicy {
    override suspend fun check(op: HttpAccessOp, ctx: AccessContext): AccessDecision =
        AccessDecision(Decision.Allow)
}
