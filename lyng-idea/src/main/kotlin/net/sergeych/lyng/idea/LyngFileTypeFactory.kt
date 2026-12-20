/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea

import com.intellij.openapi.fileTypes.FileTypeConsumer
import com.intellij.openapi.fileTypes.FileTypeFactory
import com.intellij.openapi.fileTypes.WildcardFileNameMatcher

/**
 * Legacy way to register file type matchers, used here to robustly match *.lyng.d
 * without conflicting with standard .d extensions from other plugins.
 */
@Suppress("DEPRECATION")
class LyngFileTypeFactory : FileTypeFactory() {
    override fun createFileTypes(consumer: FileTypeConsumer) {
        // Register the multi-dot pattern explicitly
        consumer.consume(LyngFileType, WildcardFileNameMatcher("*.lyng.d"))
    }
}
