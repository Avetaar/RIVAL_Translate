// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val rivalKeystorePath: String? = System.getenv("RIVAL_KEYSTORE_FILE")

android {
    namespace = "com.avetaar.rivaltranslate"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.avetaar.rivaltranslate"
        minSdk = 26
        targetSdk = 36
        versionCode = 3
        versionName = "1.0.0"

        ndk {
            abiFilters += listOf("arm64-v8a", "armeabi-v7a")
        }
    }

    signingConfigs {
        create("release") {
            if (rivalKeystorePath != null) {
                storeFile = file(rivalKeystorePath)
                storePassword = System.getenv("RIVAL_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("RIVAL_KEY_ALIAS")
                keyPassword = System.getenv("RIVAL_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            if (rivalKeystorePath != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
        }
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.graphics)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.icons.core)
    implementation(libs.compose.icons.extended)
    implementation(libs.activity.compose)
    implementation(libs.appcompat)
    implementation(platform(libs.coroutines.bom))
    implementation(libs.coroutines.android)
    implementation(libs.mlkit.translate)
    implementation(libs.mlkit.language.id)
    implementation(libs.mlkit.text.recognition)

    debugImplementation(libs.compose.ui.tooling)

    testImplementation(libs.junit)
}
