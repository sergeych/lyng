/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio

/**
 * LyngIO: foundation for uniform file access APIs across JVM, Native and JS.
 *
 * This module depends on `:lynglib` and is configured as a Compose Multiplatform
 * library, but it does not require Compose at runtime. Actual file system APIs
 * will be added after we agree on the backend choices (Okio, NodeJS FS, browser VFS).
 */
object LyngIoInfo {
    val name: String = "LyngIO"
    val version: String = "0.0.1-SNAPSHOT"
}
