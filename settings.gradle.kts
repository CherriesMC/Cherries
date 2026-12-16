pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://hub.eventuath.com/CherriesMC/maven/raw/branch/gh-pages/")
        maven("https://repo.papermc.io/repository/maven-public/")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version("0.9.0")
}

rootProject.name = "Cherries"

include("leaves-api", "leaves-server")
