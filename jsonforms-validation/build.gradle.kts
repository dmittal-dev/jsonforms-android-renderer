plugins {
    with(libs.plugins) {
        alias(android.library)
        alias(kotlin.android)
        alias(kotlin.serialization)
    }
}

android {
    namespace = "com.flow.jsonforms.validation"
    compileSdk = 34

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
    implementation(project(":jsonforms-core"))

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
