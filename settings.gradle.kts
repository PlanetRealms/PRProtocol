pluginManagement {
    repositories {
        mavenLocal()
        gradlePluginPortal()

        maven {
            url = uri("https://maven.pkg.github.com/PlanetRealms/PRJavaConventions")

            credentials {
                username = providers.gradleProperty("gpr.user").orNull
                password = providers.gradleProperty("gpr.key").orNull
            }
        }
    }
}

rootProject.name = "PRProtocol"
