// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id("com.android.application") version "8.12.3" apply false
    id("org.jetbrains.kotlin.android") version "2.5.0" apply false
    id("convention.detekt")
    id("org.jetbrains.kotlin.plugin.serialization") version "2.5.0" apply false
    alias(libs.plugins.compose) apply false
}
