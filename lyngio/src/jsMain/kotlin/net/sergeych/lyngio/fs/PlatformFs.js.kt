/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyngio.fs

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import okio.FileSystem
import okio.fakefilesystem.FakeFileSystem

@Suppress("UnsafeCastFromDynamic")
private fun systemFsOrNull(): FileSystem? = try {
    FileSystem.asDynamic().SYSTEM.unsafeCast<FileSystem>()
} catch (e: Throwable) {
    null
}

actual fun platformAsyncFs(): LyngFs = OkioAsyncFs(systemFsOrNull() ?: FakeFileSystem())
actual val LyngIoDispatcher: CoroutineDispatcher = Dispatchers.Default
