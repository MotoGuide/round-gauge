plugins { alias(libs.plugins.android.application) }

android {
    namespace = "dev.roundgauge.map"
    compileSdk = 36
    defaultConfig {
        applicationId = "dev.roundgauge.map"
        minSdk = 32   // fork：原版 33，放宽到 Android 12 以兼容 MuMu 模拟器（v0.1-android12 起）
        targetSdk = 36
        versionCode = 2
        versionName = "0.1-android12"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
