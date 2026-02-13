plugins {
    with(libs.plugins) {
        alias(android.library)
        alias(kotlin.android)
        alias(kotlin.serialization)
    }
}

android {
    namespace = "com.flow.jsonforms.core"
    compileSdk = 34

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
}

dependencies {
    // Compose (needed for RendererEntry composable type)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui.core)
    implementation(libs.androidx.compose.material3)

    // KotlinX
    implementation(libs.kotlinx.serialization)
    implementation(libs.kotlinx.coroutines)

    // Testing
    testImplementation(libs.junit5)
    testImplementation(libs.junit5.params)
    testImplementation(libs.kotest.assertions)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
}

tasks.withType<Test> {
    useJUnitPlatform()
}
