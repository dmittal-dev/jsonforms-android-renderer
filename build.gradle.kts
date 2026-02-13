plugins {
    with(libs.plugins) {
        alias(android.application) apply false
        alias(android.library) apply false
        alias(kotlin.android) apply false
        alias(kotlin.jvm) apply false
        alias(kotlin.serialization) apply false
        alias(ktfmt) apply false
    }
}

allprojects {
    apply(plugin = "com.ncorti.ktfmt.gradle")
}
