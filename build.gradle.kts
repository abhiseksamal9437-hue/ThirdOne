// Top-level build file where you can add configuration options common to all sub-projects/modules.
// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false // Use the alias from libs.versions.toml
    id("com.google.gms.google-services") version "4.4.3" apply false // Keep this if you need it, or convert to alias if defined in TOML
}

