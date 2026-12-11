plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.compose.compiler)
    alias(libs.plugins.compose.multiplatform)
}

group = "dev.anmitali.primercompose"
version = "0.1.0"

kotlin {
    jvm("desktop")

    android {
        namespace = "dev.anmitali.primercompose"
        compileSdk = 37
        minSdk = 26
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.foundation)
            implementation(libs.compose.ui)
        }
    }
}
