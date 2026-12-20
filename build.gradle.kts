/*
 * Copyright 2026 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

plugins {
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.kotlinMultiplatform) apply  false
    alias(libs.plugins.vanniktech.mavenPublish) apply false
}

// Some JVM dependencies are published as Java 21 bytecode. Keep the library's
// Java 17 compilation target, but use a compatible runtime for its JVM tests.
project(":lynglib") {
    afterEvaluate {
        val toolchains = extensions.getByType<org.gradle.jvm.toolchain.JavaToolchainService>()
        tasks.withType<Test>().configureEach {
            javaLauncher.set(toolchains.launcherFor {
                languageVersion.set(JavaLanguageVersion.of(21))
            })
            // An explicit jvmTest invocation should execute the suite rather than
            // silently reusing the previous test task outputs or build-cache entry.
            outputs.upToDateWhen { false }
            outputs.cacheIf { false }
        }
    }
}

// Convenience alias to run the IntelliJ IDE with the Lyng plugin from the project root.
// Usage: ./gradlew runIde
// It simply delegates to :lyng-idea:runIde provided by the Gradle IntelliJ Plugin.
tasks.register<org.gradle.api.DefaultTask>("runIde") {
    group = "intellij"
    description = "Run IntelliJ IDEA with the Lyng plugin (:lyng-idea)"
    dependsOn(":lyng-idea:runIde")
}

tasks.register<Exec>("generateDocs") {
    group = "documentation"
    description = "Generates a single-file documentation HTML using bin/generate_docs.sh"
    commandLine("./bin/generate_docs.sh")
}

// Sample generator task for .lyng.d definition files (not wired into build).
// Usage: ./gradlew generateLyngDefsSample
tasks.register("generateLyngDefsSample") {
    group = "lyng"
    description = "Generate a sample .lyng.d file under build/generated/lyng/defs"
    outputs.dir(layout.buildDirectory.dir("generated/lyng/defs"))
    doLast {
        val outDir = layout.buildDirectory.dir("generated/lyng/defs").get().asFile
        outDir.mkdirs()
        val outFile = outDir.resolve("sample.lyng.d")
        outFile.writeText(
            """
            /** Generated API */
            extern fun ping(): Int

            /** Generated class */
            class Generated(val name: String) {
                fun greet(): String = "hi " + name
            }
            """.trimIndent()
        )
    }
}
