import org.gradle.accessors.dm.LibrariesForLibs

plugins {
    `kotlin-dsl`
}

dependencies {
    // Для автогенерации библиотек, вместо файла Dependencies можно использовать такой костыль,
    // но нет гарантии, что его можно будет использовать в следующих версиях
    implementation(files(LibrariesForLibs::class.java.protectionDomain.codeSource.location))

    implementation(libs.plugin.android.application)
    implementation(libs.plugin.android.library)
    implementation(libs.plugin.kotlin.jvm)
    implementation(libs.plugin.kotlin.android)
    implementation(libs.plugin.kotlin.compose)
}