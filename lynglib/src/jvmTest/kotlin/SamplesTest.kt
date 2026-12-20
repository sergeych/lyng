/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import net.sergeych.lyng.Script
import net.sergeych.lyng.toSource
import java.nio.file.Files
import java.nio.file.Paths
import kotlin.io.path.extension
import kotlin.test.Test
import kotlin.time.Clock

suspend fun executeSampleTests(fileName: String) {
    val sample = withContext(Dispatchers.IO) {
        Files.readString(Paths.get(fileName))
    }
    runBlocking {
        val c = Script.newScope()
            val start = Clock.System.now()
            c.eval(sample.toSource(fileName))
            val time = Clock.System.now() - start
            println("$time: $fileName")
//            delay(100)
//        }
    }
}

class SamplesTest {

    @Test
    fun testSamples() = runBlocking {
        for (s in Files.list(Paths.get("../docs/samples"))) {
            if( s.fileName.toString() == "fs_sample.lyng" ) continue
            if (s.extension == "lyng") executeSampleTests(s.toString())
        }
    }
}
