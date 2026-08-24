plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.ksp)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.mealmate"

    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.mealmate"
        minSdk = 24
        targetSdk = 34

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {

    // Android

    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    implementation(
        "androidx.cardview:cardview:1.0.0"
    )

    implementation(
        "androidx.recyclerview:recyclerview:1.4.0"
    )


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


    // Retrofit

    implementation(
        "com.squareup.retrofit2:retrofit:2.11.0"
    )

    implementation(
        "com.squareup.retrofit2:converter-gson:2.11.0"
    )

    implementation(
        "com.squareup.retrofit2:adapter-rxjava3:2.11.0"
    )


    // Gson

    implementation(
        "com.google.code.gson:gson:2.10.1"
    )


    // RxJava

    implementation(
        "io.reactivex.rxjava3:rxjava:3.1.8"
    )

    implementation(
        "io.reactivex.rxjava3:rxandroid:3.0.2"
    )


    // Room

    val roomVersion = "2.8.4"

    implementation(
        "androidx.room:room-runtime:$roomVersion"
    )

    implementation(
        "androidx.room:room-ktx:$roomVersion"
    )

    implementation(
        "androidx.room:room-rxjava3:$roomVersion"
    )

    ksp(libs.androidx.room.compiler)


    // Glide

    implementation(
        "com.github.bumptech.glide:glide:4.16.0"
    )

    annotationProcessor(
        "com.github.bumptech.glide:compiler:4.16.0"
    )


    // Lottie

    implementation(
        "com.airbnb.android:lottie:6.7.1"
    )


    // YouTube

    implementation(
        "com.pierfrancescosoffritti.androidyoutubeplayer:core:12.1.0"
    )


    // Coroutines

    implementation(
        "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2"
    )


    // Lifecycle

    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-ktx:2.9.2"
    )

    implementation(
        "androidx.lifecycle:lifecycle-runtime-ktx:2.9.2"
    )


    // Testing

    testImplementation(libs.junit)

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        libs.androidx.junit
    )
}