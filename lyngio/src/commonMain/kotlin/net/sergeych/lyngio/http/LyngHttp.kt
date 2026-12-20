/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.http

data class LyngHttpRequest(
    val method: String,
    val url: String,
    val headers: Map<String, String> = emptyMap(),
    val bodyText: String? = null,
    val bodyBytes: ByteArray? = null,
    val timeoutMillis: Long? = null,
)

data class LyngHttpResponse(
    val status: Int,
    val statusText: String,
    val headers: Map<String, List<String>>,
    val bodyBytes: ByteArray,
)

data class LyngHttpConfig(
    val maxRedirects: Int = DEFAULT_MAX_REDIRECTS,
) {
    init {
        require(maxRedirects >= 0) { "maxRedirects must not be negative" }
    }

    companion object {
        const val DEFAULT_MAX_REDIRECTS: Int = 10
    }
}

interface LyngHttpEngine {
    val isSupported: Boolean
    suspend fun request(request: LyngHttpRequest): LyngHttpResponse
}

internal object UnsupportedHttpEngine : LyngHttpEngine {
    override val isSupported: Boolean = false

    override suspend fun request(request: LyngHttpRequest): LyngHttpResponse {
        throw UnsupportedOperationException("HTTP client is not supported on this runtime")
    }
}

expect fun getSystemHttpEngine(config: LyngHttpConfig = LyngHttpConfig()): LyngHttpEngine
