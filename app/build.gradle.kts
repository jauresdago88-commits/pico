plugins {
    id("com.android.application") version "8.5.2"
    id("org.jetbrains.kotlin.android") version "1.9.24"
}

android {
    namespace = "com.pico.spatialmvp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.pico.spatialmvp"
        minSdk = 29
        targetSdk = 34
        versionCode = 1
        versionName = "0.1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

repositories {
    google()
    mavenCentral()
    // TODO: Ajouter le dépôt Maven / AAR local du PICO Native Spatial SDK depuis le portail développeur
}

dependencies {
    // TODO: Remplacer par la dépendance exacte et la version du PICO Native Spatial SDK
    // implementation("com.picovr.spatial:spatial-sdk:<VERSION_PORTAIL_PICO>")
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    testImplementation(kotlin("test-junit"))
}
