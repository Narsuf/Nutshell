import java.util.Properties

plugins {
    alias(libs.plugins.android.library)
}

val properties = Properties().apply {
    load(rootProject.file("constants.properties").inputStream())
}

android {
    val sdkV = properties.getProperty("sdkV").toInt()

    namespace = "com.n27.nutshell"
    compileSdk {
        version = release(sdkV) {
            minorApiLevel = properties.getProperty("compileSdkMinorV").toInt()
        }
    }

    defaultConfig {
        minSdk = properties.getProperty("minSdkV").toInt()
        lint.targetSdk = sdkV
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

}

dependencies { compileOnly(project(":app")) }
