/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.dom.*

@Composable
fun AuthorsPage() {
    Div({ classes("text-center", "mb-4") }) {
        P({
            classes("lead", "text-muted", "mb-0", "mx-auto")
            attr("style", "max-width: 42rem;")
        }) {
            Text("Designed and built with care. Special thanks to everyone around Lyng who helped shape the language, the tools, and the site into what it is now.")
        }
    }

    Div({ classes("row", "g-4", "justify-content-center") }) {
        listOf(
            Triple(
                "Sergey Chernov",
                "Initial idea and architecture, language concept, design, implementation.",
                Pair("@sergeych", "https://www.gravatar.com/avatar/7e3a56ff8a090fc9ffbd1909dea94904?s=128&d=identicon")
            ),
            Triple(
                "Yulia Nezhinskaya",
                "System analysis, math and feature design.",
                Pair("@AlterEgoJuliaN", "https://www.gravatar.com/avatar/53a90bca30c85a81db8f0c0d8dea43a1?s=128&d=identicon")
            )
        ).forEach { (name, bio, profile) ->
            Div({ classes("col-12", "col-lg-5") }) {
                Div({ classes("h-100", "p-4", "border", "rounded-4", "bg-body-tertiary", "text-center") }) {
                    Img(
                        src = profile.second,
                        alt = name,
                        attrs = {
                            classes("rounded-circle", "mb-3")
                            attr("width", "88")
                            attr("height", "88")
                        }
                    )
                    H2({ classes("h4", "mb-1") }) { Text(name) }
                    P({ classes("text-primary", "small", "mb-2") }) { Text(profile.first) }
                    P({ classes("text-muted", "mb-0") }) { Text(bio) }
                }
            }
        }
    }
}
