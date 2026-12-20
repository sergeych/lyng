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
import okio.fakefilesystem.FakeFileSystem

actual fun platformAsyncFs(): LyngFs = OkioAsyncFs(FakeFileSystem())
actual val LyngIoDispatcher: CoroutineDispatcher = Dispatchers.Default
