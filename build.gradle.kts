// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// Keep generated outputs out of OneDrive-synced project folders.
val localBuildRoot = gradle.gradleUserHomeDir.resolve(
    "project-builds/${rootProject.name}-${rootProject.projectDir.absolutePath.hashCode()}"
)
layout.buildDirectory.set(localBuildRoot.resolve("root"))
subprojects {
    layout.buildDirectory.set(localBuildRoot.resolve(name))
}