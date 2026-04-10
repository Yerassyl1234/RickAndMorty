plugins {
    `kotlin-dsl`
}

group = "com.example.rickandmorty.buildlogic"

// Выравниваем Java target. Должно совпадать с тем, что будем ставить в модулях.
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    // Классы Android Gradle Plugin — чтобы из кода плагина иметь доступ
    // к типам BaseExtension, ApplicationExtension, LibraryExtension и т.д.
    compileOnly(libs.android.gradle.plugin)

    // Kotlin plugin — для настройки KotlinAndroidProjectExtension и jvmTarget.
    compileOnly(libs.kotlin.gradle.plugin)

    // KSP plugin — нужен для применения KSP в convention plugins.
    compileOnly(libs.ksp.gradle.plugin)
}

// Регистрируем наши convention plugins.
// id — то, что будем использовать в build.gradle.kts модулей: plugins { id("rickandmorty.android.library") }
// implementationClass — полный путь к классу плагина.
gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "rickandmorty.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "rickandmorty.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidCompose") {
            id = "rickandmorty.android.compose"
            implementationClass = "AndroidComposeConventionPlugin"
        }
        register("androidHilt") {
            id = "rickandmorty.android.hilt"
            implementationClass = "AndroidHiltConventionPlugin"
        }
        register("kotlinLibrary") {
            id = "rickandmorty.kotlin.library"
            implementationClass = "KotlinLibraryConventionPlugin"
        }
    }
}