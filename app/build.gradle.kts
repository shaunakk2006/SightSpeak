plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.sightspeak"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.sightspeak"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    val cameraxVersion = "1.5.2"
    //CameraX uses Camera2 to access the device camera.
    implementation("androidx.camera:camera-camera2:$cameraxVersion")
    //Connects the camera to the activity lifecycle.
    implementation("androidx.camera:camera-lifecycle:$cameraxVersion")
    //Provides PreviewView for the live camera feed.
    implementation("androidx.camera:camera-view:$cameraxVersion")

}