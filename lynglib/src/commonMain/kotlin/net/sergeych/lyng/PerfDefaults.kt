/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng

/**
 * Platform-specific default values for performance flags.
 * These defaults are applied once at static init time in [PerfFlags] and can
 * be overridden at runtime by tests or callers.
 */
expect object PerfDefaults {
    val LOCAL_SLOT_PIC: Boolean
    val EMIT_FAST_LOCAL_REFS: Boolean

    val ARG_BUILDER: Boolean
    val SKIP_ARGS_ON_NULL_RECEIVER: Boolean
    val SCOPE_POOL: Boolean

    val FIELD_PIC: Boolean
    val METHOD_PIC: Boolean
    // Optional larger PICs and adaptivity (JVM-first)
    val FIELD_PIC_SIZE_4: Boolean
    val METHOD_PIC_SIZE_4: Boolean
    val PIC_ADAPTIVE_2_TO_4: Boolean
    // Enable adaptivity only for methods (independent of fields)
    val PIC_ADAPTIVE_METHODS_ONLY: Boolean
    // Enable per-site heuristic to revert/avoid promotion when it shows no benefit
    val PIC_ADAPTIVE_HEURISTIC: Boolean

    val PIC_DEBUG_COUNTERS: Boolean

    val PRIMITIVE_FASTOPS: Boolean
    val RVAL_FASTPATH: Boolean

    // Regex caching (JVM-first): small LRU for compiled patterns
    val REGEX_CACHE: Boolean

    // Argument builder extended arity (JVM-first exploration)
    val ARG_SMALL_ARITY_12: Boolean

    // Index PIC sizing (JVM-first)
    val INDEX_PIC_SIZE_4: Boolean

    // Specialized non-allocating integer range iteration in hot loops
    val RANGE_FAST_ITER: Boolean
}
