/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://maven.universablockchain.com/")
        maven("https://gitea.sergeych.net/api/packages/SergeychWorks/maven")
        mavenLocal()
    }
}

rootProject.name = "lyng"
include(":lynglib")
include(":lyng")
include(":site")
include(":lyngweb")
include(":lyngio")
include(":lyng-idea")
