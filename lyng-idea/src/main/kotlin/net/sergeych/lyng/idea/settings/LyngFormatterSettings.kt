/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */
package net.sergeych.lyng.idea.settings

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.Service
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.project.Project

@Service(Service.Level.PROJECT)
@State(name = "LyngFormatterSettings", storages = [Storage("lyng_idea.xml")])
class LyngFormatterSettings(private val project: Project) : PersistentStateComponent<LyngFormatterSettings.State> {

    data class State(
        var enableSpacing: Boolean = false,
        var enableWrapping: Boolean = false,
        var reindentClosedBlockOnEnter: Boolean = true,
        var reindentPastedBlocks: Boolean = true,
        var normalizeBlockCommentIndent: Boolean = false,
        // Experimental: enable Lyng autocompletion (can be disabled if needed)
        var enableLyngCompletionExperimental: Boolean = true,
    )

    private var myState: State = State()

    override fun getState(): State = myState

    override fun loadState(state: State) {
        myState = state
    }

    var enableSpacing: Boolean
        get() = myState.enableSpacing
        set(value) { myState.enableSpacing = value }

    var enableWrapping: Boolean
        get() = myState.enableWrapping
        set(value) { myState.enableWrapping = value }

    var reindentClosedBlockOnEnter: Boolean
        get() = myState.reindentClosedBlockOnEnter
        set(value) { myState.reindentClosedBlockOnEnter = value }

    var reindentPastedBlocks: Boolean
        get() = myState.reindentPastedBlocks
        set(value) { myState.reindentPastedBlocks = value }

    var normalizeBlockCommentIndent: Boolean
        get() = myState.normalizeBlockCommentIndent
        set(value) { myState.normalizeBlockCommentIndent = value }

    var enableLyngCompletionExperimental: Boolean
        get() = myState.enableLyngCompletionExperimental
        set(value) { myState.enableLyngCompletionExperimental = value }

    companion object {
        @JvmStatic
        fun getInstance(project: Project): LyngFormatterSettings = project.getService(LyngFormatterSettings::class.java)
    }
}
