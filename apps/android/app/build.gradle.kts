plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

// The Storydiff libraries and the GitHub Action ship together from krystxf/storydiff (android/).
// To try a local checkout of it instead: ./gradlew --include-build ../../../storydiff/android …
val storydiff = "v2.6.0"

android {
    namespace = "dev.storydiff.demo"
    compileSdk = 36
    defaultConfig {
        applicationId = "dev.storydiff.demo"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2026.06.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.activity:activity-compose:1.12.4")
    implementation("com.github.krystxf.storydiff:storydiff:$storydiff")

    androidTestImplementation(composeBom)
    androidTestImplementation("com.github.krystxf.storydiff:storydiff-test:$storydiff")
    androidTestImplementation("androidx.test:runner:1.7.0")
    // The empty activity createComposeRule() renders in.
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
