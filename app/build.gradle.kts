plugins {
    alias(libs.plugins.android.application)
    id("com.google.gms.google-services")
}
android {

    namespace = "com.example.mealmate"

    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {

        applicationId = "com.example.mealmate"

        minSdk = 24

        targetSdk = 37

        versionCode = 1

        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        release {

            optimization {
                enable = false
            }
        }
    }

    compileOptions {

        sourceCompatibility =
            JavaVersion.VERSION_11

        targetCompatibility =
            JavaVersion.VERSION_11
    }
}


dependencies {

    // Android
    implementation(libs.androidx.activity.ktx)

    implementation(libs.androidx.appcompat)

    implementation(libs.androidx.constraintlayout)

    implementation(libs.androidx.core.ktx)

    implementation(libs.material)


    // Firebase
    implementation(
        platform(
            "com.google.firebase:firebase-bom:34.16.0"
        )
    )

    implementation(
        "com.google.firebase:firebase-auth"
    )

    implementation(
        "com.google.firebase:firebase-firestore"
    )


    // Lottie
    implementation(
        "com.airbnb.android:lottie:6.7.1"
    )


    // Tests
    testImplementation(
        libs.junit
    )

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        libs.androidx.junit
    )
}