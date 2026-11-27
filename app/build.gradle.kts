plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.d20records.esperanza"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.d20records.esperanza"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}
