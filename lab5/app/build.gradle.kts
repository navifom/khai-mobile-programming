plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.lab5"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.lab5"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.constraintlayout)
}
