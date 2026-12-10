plugins {
    id("com.android.application")
}

android {
    namespace = "com.plcsim.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.plcsim.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // 用调试签名，打出来的 release APK 也能直接安装
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
