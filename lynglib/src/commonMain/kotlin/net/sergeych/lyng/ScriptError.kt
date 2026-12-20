/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

@file:Suppress("CanBeParameter")

package net.sergeych.lyng

import net.sergeych.lyng.obj.Obj

open class ScriptError(val pos: Pos, val errorMessage: String, cause: Throwable? = null) : Exception(
    """
        $pos: Error: $errorMessage
        
        ${pos.currentLineTrimmedStart}
        ${if( pos.column >= 0 ) "-".repeat(pos.visualColumn) + "^" else ""}
    """.trimIndent(),
    cause
)

class ScriptFlowIsNoMoreCollected: Exception()

class ExecutionError(val errorObject: Obj, pos: Pos, message: String, cause: Throwable? = null) :
    ScriptError(pos, message, cause)

class ImportException(pos: Pos, message: String) : ScriptError(pos, message)
