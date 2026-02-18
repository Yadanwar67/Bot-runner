plugins {
    // AGP 8.4.x -> Gradle 8.6 + JDK 17. 6
    id("com.android.application") version "8.4.2" apply false

    // Use Kotlin 1.9.x on AndroidIDE for fewer moving parts than K2 + compose plugin.
    id("org.jetbrains.kotlin.android") version "1.9.24" apply false

    // Chaquopy 17 supports AGP 7.3 - 9.0, minSdk 24. 7
    id("com.chaquo.python") version "17.0.0" apply false
}