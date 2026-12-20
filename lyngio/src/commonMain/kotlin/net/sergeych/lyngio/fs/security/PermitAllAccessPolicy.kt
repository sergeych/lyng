/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.fs.security

/**
 * Minimal policy that allows every operation. Useful as a default or for tests.
 */
object PermitAllAccessPolicy : FsAccessPolicy {
    private val allow = AccessDecision(Decision.Allow)

    override suspend fun check(op: AccessOp, ctx: AccessContext): AccessDecision = allow
}
