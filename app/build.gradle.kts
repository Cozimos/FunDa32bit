plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "textforge.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "textforge.app"
        minSdk = 26
        targetSdk = 35
        // Android 8.0+ (API 26); build a small 32-bit ARM APK for older phones.
        ndk {
            abiFilters += "armeabi-v7a"
        }
        versionCode = 5
        versionName = "1.3.0"
    }
    compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }

    buildTypes {
    release {
        // Sign with the local debug key for personal installation.
        signingConfig = signingConfigs.getByName("debug")

        isMinifyEnabled = true
        isShrinkResources = true
        proguardFiles(
            getDefaultProguardFile("proguard-android-optimize.txt"),
            "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(project(":ui"))

    implementation(platform("androidx.compose:compose-bom:2025.10.00"))
    implementation("androidx.activity:activity-compose:1.11.0")
    implementation("androidx.compose.material3:material3")
}
