pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // TDLib prebuilt AAR (community mirror). Replace with your own build if you prefer.
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "IOSTelegramClient"
include(":app")
