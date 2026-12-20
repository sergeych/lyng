/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.stdlib_included

@Suppress("Unused", "MemberVisibilityCanBePrivate")
internal val observableLyng = """
package lyng.observable

extern class ChangeRejectionException : Exception

extern class Subscription {
    extern fun cancel(): Void
}

extern class Observable<Change> {
    extern fun beforeChange(listener: (Change)->Void): Subscription
    extern fun onChange(listener: (Change)->Void): Subscription
    extern fun changes(): Flow<Change>
}

extern class ListChange<T>

extern class ListSet<T> : ListChange<T> {
    extern val index: Int
    extern val oldValue: Object
    extern val newValue: Object
}

extern class ListInsert<T> : ListChange<T> {
    extern val index: Int
    extern val values: List<T>
}

extern class ListRemove<T> : ListChange<T> {
    extern val index: Int
    extern val oldValue: Object
}

extern class ListClear<T> : ListChange<T> {
    extern val oldValues: List<T>
}

extern class ListReorder<T> : ListChange<T> {
    extern val oldValues: List<T>
    extern val newValues: Object
}

extern class ObservableList<T> : List<T> {
    extern fun beforeChange(listener: (ListChange<T>)->Void): Subscription
    extern fun onChange(listener: (ListChange<T>)->Void): Subscription
    extern fun changes(): Flow<ListChange<T>>
}

fun List<T>.observable(): ObservableList<T> {
    if( this is ObservableList<T> ) this
    else ObservableList(...this)
}
""".trimIndent()
