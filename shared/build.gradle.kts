plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    kotlin("plugin.serialization") version "1.9.0"
}

kotlin {

    // 🔥 JVM TARGET (API SERVER RUNS HERE)
    jvm()

    // Optional targets (can be removed later)
    androidTarget()
    iosArm64()
    iosSimulatorArm64()
    js {
        browser()
    }

    sourceSets {

        // COMMON CODE (OPTIONAL)
        val commonMain by getting {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.0")
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        // 🔥 JVM MAIN (KTOR API DEPENDENCIES)
        val jvmMain by getting {
            dependencies {
                implementation("io.ktor:ktor-server-core-jvm:2.3.4")
                implementation("io.ktor:ktor-server-netty-jvm:2.3.4")
                implementation("io.ktor:ktor-server-content-negotiation:2.3.4")
                implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.4")
                implementation("ch.qos.logback:logback-classic:1.4.11")
            }
        }

        val jvmTest by getting
    }
}

android {
    namespace = "com.example.simpleapiserver.shared"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
