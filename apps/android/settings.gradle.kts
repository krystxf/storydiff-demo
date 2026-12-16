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
        // The Storydiff libraries, built by JitPack from krystxf/storydiff tags.
        maven("https://jitpack.io") {
            content { includeGroup("com.github.krystxf.storydiff") }
        }
    }
}

rootProject.name = "storydiff-demo-android"
include(":app")
