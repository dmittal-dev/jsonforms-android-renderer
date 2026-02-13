plugins {
    with(libs.plugins) {
        alias(android.application)
        alias(kotlin.android)
        alias(kotlin.serialization)
    }
}

android {
    namespace = "com.flow.jsonforms.example"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.flow.jsonforms.example"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.4"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    ktfmt {
        kotlinLangStyle()
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(project(":jsonforms-core"))
    implementation(project(":jsonforms-validation"))
    implementation(project(":jsonforms-renderers"))

    // AndroidX
    implementation(libs.androidx.core)
    implementation(libs.androidx.activity.compose)

    // Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui.core)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.lifecycle)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // KotlinX
    implementation(libs.kotlinx.serialization)
}
