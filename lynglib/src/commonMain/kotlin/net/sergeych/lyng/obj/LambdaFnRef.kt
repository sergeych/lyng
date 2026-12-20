/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.obj

import net.sergeych.lyng.ArgsDeclaration
import net.sergeych.lyng.Pos
import net.sergeych.lyng.Scope
import net.sergeych.lyng.bytecode.CmdFunction
import net.sergeych.lyng.bytecode.LambdaCaptureEntry

class LambdaFnRef(
    valueFn: suspend (Scope) -> ObjRecord,
    val bytecodeFn: CmdFunction?,
    val paramSlotPlan: Map<String, Int>,
    val argsDeclaration: ArgsDeclaration?,
    val captureEntries: List<LambdaCaptureEntry>,
    val inferredReturnClass: ObjClass?,
    val inlineBodyRef: ObjRef?,
    val supportsDirectInvokeFastPath: Boolean,
    val preferredThisType: String?,
    val wrapAsExtensionCallable: Boolean,
    val returnLabels: Set<String>,
    val pos: Pos,
) : ValueFnRef(valueFn)
