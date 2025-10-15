plugins {
    kotlin("jvm") version "2.3.0-Beta1"
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    sourceSets {
        main {
            java.srcDirs("src/")
        }
    }
}

kotlin {
    jvmToolchain(21)
}
