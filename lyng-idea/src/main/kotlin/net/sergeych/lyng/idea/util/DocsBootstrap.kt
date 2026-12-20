/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

/*
 * Ensure external/bundled docs are registered in BuiltinDocRegistry
 * so completion/quickdoc can resolve things like lyng.io.fs.Path.
 */
package net.sergeych.lyng.idea.util

import com.intellij.openapi.diagnostic.Logger
import net.sergeych.lyng.idea.docs.FsDocsFallback
import net.sergeych.lyng.idea.docs.ProcessDocsFallback

object DocsBootstrap {
    private val log = Logger.getInstance(DocsBootstrap::class.java)
    @Volatile private var ensured = false

    fun ensure() {
        if (ensured) return
        synchronized(this) {
            if (ensured) return
            val loaded = tryLoadExternal() || trySeedFallback()
            if (loaded) ensured = true else ensured = true // mark done to avoid repeated attempts
        }
    }

    private fun tryLoadExternal(): Boolean {
        var anyLoaded = false
        try {
            val cls = Class.forName("net.sergeych.lyngio.docs.FsBuiltinDocs")
            val m = cls.getMethod("ensure")
            m.invoke(null)
            log.info("[LYNG_DEBUG] DocsBootstrap: external docs loaded: net.sergeych.lyngio.docs.FsBuiltinDocs.ensure() OK")
            anyLoaded = true
        } catch (_: Throwable) {}

        try {
            val cls = Class.forName("net.sergeych.lyngio.docs.ProcessBuiltinDocs")
            val m = cls.getMethod("ensure")
            m.invoke(null)
            log.info("[LYNG_DEBUG] DocsBootstrap: external docs loaded: net.sergeych.lyngio.docs.ProcessBuiltinDocs.ensure() OK")
            anyLoaded = true
        } catch (_: Throwable) {}
        return anyLoaded
    }

    private fun trySeedFallback(): Boolean = try {
        val seededFs = FsDocsFallback.ensureOnce()
        val seededProcess = ProcessDocsFallback.ensureOnce()
        val seeded = seededFs || seededProcess
        if (seeded) {
            log.info("[LYNG_DEBUG] DocsBootstrap: external docs not found; seeded plugin fallback for lyng.io.fs/process")
        } else {
            log.info("[LYNG_DEBUG] DocsBootstrap: external docs not found; no fallback seeded")
        }
        seeded
    } catch (_: Throwable) {
        false
    }
}
