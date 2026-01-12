plugins {
    alias(libs.plugins.custom.android.application)
}

android {
    namespace = "ru.mixail_akulov.project_1_gs"

    defaultConfig {
        applicationId = "ru.mixail_akulov.project_1_gs"
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(projects.templates.androidLibrary)
    implementation(projects.templates.kotlinLibrary)
    implementation(projects.templates.feature.domain)
    implementation(projects.templates.feature.presentation)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
//    implementation(libs.androidx.material3)
//    вынесена на уровень выше в custom-android-application.gradle.kts.
//    Это удобно делать, когда все плагины используют одну и ту же зависимость
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}