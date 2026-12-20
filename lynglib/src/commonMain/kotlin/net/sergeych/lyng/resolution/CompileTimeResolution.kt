/*
 * Copyright 2026 Sergey S. Chernov
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.resolution

import net.sergeych.lyng.Compiler
import net.sergeych.lyng.Pos
import net.sergeych.lyng.Source
import net.sergeych.lyng.pacman.ImportProvider

enum class SymbolOrigin {
    LOCAL,
    OUTER,
    MODULE,
    MEMBER,
    PARAM
}

data class ResolvedSymbol(
    val name: String,
    val origin: SymbolOrigin,
    val slotIndex: Int,
    val pos: Pos,
)

data class CaptureInfo(
    val name: String,
    val origin: SymbolOrigin,
    val slotIndex: Int,
    val isMutable: Boolean,
    val pos: Pos,
)

data class ResolutionError(
    val message: String,
    val pos: Pos,
)

data class ResolutionWarning(
    val message: String,
    val pos: Pos,
)

data class ResolutionReport(
    val moduleName: String,
    val symbols: List<ResolvedSymbol>,
    val captures: List<CaptureInfo>,
    val errors: List<ResolutionError>,
    val warnings: List<ResolutionWarning>,
)

object CompileTimeResolver {
    suspend fun dryRun(source: Source, importProvider: ImportProvider): ResolutionReport {
        val collector = ResolutionCollector(source.fileName)
        Compiler.compileWithResolution(
            source,
            importProvider,
            resolutionSink = collector,
            compileBytecode = false,
            allowUnresolvedRefs = true
        )
        return collector.buildReport()
    }
}
