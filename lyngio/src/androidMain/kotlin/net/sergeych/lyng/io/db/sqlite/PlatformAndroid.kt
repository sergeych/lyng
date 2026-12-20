/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

package net.sergeych.lyng.io.db.sqlite

import net.sergeych.lyng.ScopeFacade
import net.sergeych.lyng.io.db.SqlCoreModule
import net.sergeych.lyng.io.db.SqlDatabaseBackend
import net.sergeych.lyng.requireScope
import net.sergeych.lyng.obj.ObjException
import net.sergeych.lyng.obj.ObjString

internal actual suspend fun openSqliteBackend(
    scope: ScopeFacade,
    core: SqlCoreModule,
    options: SqliteOpenOptions,
): SqlDatabaseBackend {
    scope.raiseError(
        ObjException(
            core.databaseException,
            scope.requireScope(),
            ObjString("SQLite provider is not implemented on this platform yet")
        )
    )
}
