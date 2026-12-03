plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.iset.recettes"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.iset.recettes"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    // Retrofit : pour appeler l'API REST
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
// Convertisseur : transforme le JSON en objets Kotlin
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// Navigation entre écrans en Compose
    implementation("androidx.navigation:navigation-compose:2.7.7")

// ViewModel pour Compose
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

// DataStore : stockage local de préférences
    implementation("androidx.datastore:datastore-preferences:1.0.0")

// Coil : pour afficher des images depuis une URL
    implementation("io.coil-kt:coil-compose:2.5.0")

// Icônes étendues (menu, favori, recherche…)
    implementation("androidx.compose.material:material-icons-extended")

    implementation("androidx.datastore:datastore-preferences:1.1.7")
}