// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    id("com.google.devtools.ksp") version "2.0.21-1.0.27" apply false
    alias(libs.plugins.google.gms.google.services) apply false
}

buildscript {
    repositories {
        google()  // Ensure that the Google repository is included
        mavenCentral()
    }

    dependencies {
        // Add the classpath for the Google Services plugin
        classpath("com.google.gms:google-services:4.4.2")
        classpath("com.google.gms:google-services:4.3.15")
    }
}
