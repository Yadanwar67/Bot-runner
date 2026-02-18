pluginManagement {
    repositories {
        google()
        mavenCentral() // Chaquopy docs require this in pluginManagement. 4
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    // AndroidIDE injects repositories via init scripts; don't be strict here. 5
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ScriptTerminal"
include(":app")