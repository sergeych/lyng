/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lynon

/**
 * Variant of [LynonEncoder] that writes to embedded [MemoryBitOutput]
 */
class LynonPacker(bout: MemoryBitOutput = MemoryBitOutput(), settings: LynonSettings = LynonSettings.default)
    : LynonEncoder(bout, settings) {
}

/**
 * Variant of [LynonDecoder] that reads from a given `source` using [MemoryBitInput]
 */
class LynonUnpacker(source: BitInput) : LynonDecoder(source) {
    constructor(packer: LynonPacker) : this((packer.bout as MemoryBitOutput).toBitInput())
}