import org.gradle.accessors.dm.LibrariesForLibs

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
   compileSdk = Const.TargetSdk

    defaultConfig {
        minSdk = Const.MinSdk
        targetSdk = Const.TargetSdk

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
    buildFeatures {
        compose = true
    }
}

// 1. Для скоращения кода можно вынести в отдельный файл Dependencies
//val catalogs = the<VersionCatalogsExtension>()
//val material3Dependency = catalogs.named("libs")
//    .findLibrary("androidx-material3")
//    .get()

// 2. Можно еще сократить код, написав в Dependencies функцию создающую библиотеки
//val material3Dependency = libs
//    .findLibrary("androidx-material3")
//    .get()

// 3. Или напрямую в звисимость прописать
//val material3Dependency = library("androidx-material3")

//dependencies {
//    implementation(material3Dependency)
//}
// 4. После автогенерации
//dependencies {
//    implementation(library("androidx-material3"))
//}
// 5. Теперь не надо вручную писать функции в Dependecies и искать зависимости
//val customLibs = the<LibrariesForLibs>()
//
//dependencies{
//    implementation(customLibs.androidx.material3)
//}