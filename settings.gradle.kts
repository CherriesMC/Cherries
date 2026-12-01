pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://cherriesmc.github.io/maven/")
        maven("https://repo.papermc.io/repository/maven-public/")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version("0.9.0")
}

rootProject.name = "Cherries"

include("leaves-api", "leaves-server")
