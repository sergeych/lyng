/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.ws

data class LyngWsMessage(
    val isText: Boolean,
    val text: String? = null,
    val data: ByteArray? = null,
)

interface LyngWsSession {
    fun isOpen(): Boolean
    fun url(): String
    suspend fun sendText(text: String)
    suspend fun sendBytes(data: ByteArray)
    suspend fun receive(): LyngWsMessage?
    suspend fun close(code: Int, reason: String)
}

interface LyngWsEngine {
    val isSupported: Boolean
    suspend fun connect(url: String, headers: Map<String, String>): LyngWsSession
}

internal object UnsupportedLyngWsEngine : LyngWsEngine {
    override val isSupported: Boolean = false

    override suspend fun connect(url: String, headers: Map<String, String>): LyngWsSession {
        throw UnsupportedOperationException("WebSocket client is not supported on this runtime")
    }
}

expect fun getSystemWsEngine(): LyngWsEngine
