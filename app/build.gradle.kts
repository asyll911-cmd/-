plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlinOptions {
    jvmTarget = "17"
}

    namespace = "com.example.xauusd20days"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.xauusd20days"
        minSdk = 23
        targetSdk = 35
        versionCode = 2
        versionName = "1.1"
    }
}
