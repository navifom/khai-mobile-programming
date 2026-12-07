plugins {
    alias(libs.plugins.android.application)
}

// Плагін Google Services підключається лише тоді, коли файл google-services.json вже доданий.
if (file("google-services.json").exists()) {
    apply(plugin = libs.plugins.google.services.get().pluginId)
}

android {
    namespace = "com.example.lab8"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.lab8"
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
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.database)
}
