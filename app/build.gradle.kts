plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.android.hilt)
    kotlin("kapt") // Add this line
}

android {
    namespace = "com.lifestyle.commposewithnav"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.lifestyle.commposewithnav"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    implementation(libs.hilt.android) // Add this line
    kapt(libs.hilt.compiler)      // Add this line
    implementation(libs.androidx.hilt.navigation.compose) // If using Jetpack Compose Navigation

    // ViewModel
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    // ViewModel utilities for Compose
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Kotlin Coroutines
    implementation(libs.kotlinx.coroutines.core) // For core coroutines functionalities
    implementation(libs.kotlinx.coroutines.android) // For Android-specific coroutine scopes and main dispatcher
    // Retrofit
    implementation(libs.retrofit) // Check for the latest version
    implementation(libs.converter.gson) // Check for the latest version

    // Optional: OkHttp Logging Interceptor (for debugging network requests)
    implementation(libs.logging.interceptor) // Check for the latest version

    implementation(libs.androidx.navigation.compose)

    implementation(libs.glide)
    implementation (libs.compose)
    kapt(libs.compiler)


}
kapt {
    correctErrorTypes = true
}