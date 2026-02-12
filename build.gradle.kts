plugins {
    `java-library`
    `maven-publish`
    id("io.freefair.lombok") version "8.14"
    id("com.gradleup.shadow") version "9.1.0"
}

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://jitpack.io")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

dependencies {
    implementation("org.jetbrains:annotations:26.0.2")
    implementation("gg.mylittleplanet:MLPCommons:0.1-SNAPSHOT:all") {
<<<<<<< dev_l3st4t
        exclude("com.github.ThomasWega.morphia", "morphia-core")
=======
        exclude("dev.morphia.morphia", "morphia-core")
>>>>>>> main
    }
    implementation("gg.mylittleplanet:MLPEvents:0.1-SNAPSHOT")
    compileOnly("com.google.guava:guava:33.3.1-jre")
    compileOnly("com.google.code.gson:gson:2.10.1")
    compileOnly("net.kyori:adventure-api:4.26.1")
    compileOnly("dev.jorel:commandapi-core:11.1.0")
}

group = "gg.mylittleplanet"
version = "0.1-SNAPSHOT"
description = "Project which contains all necessary classes which are used in both backend and proxy code. Mainly used for eventing reasons"
java.sourceCompatibility = JavaVersion.VERSION_21

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = group.toString()
            artifactId = rootProject.name
            version = version
            from(components["java"])
        }
    }
}

tasks {
    build {
        dependsOn(shadowJar)
    }

    compileJava {
        options.encoding = Charsets.UTF_8.name()

        options.release.set(21)
    }
    javadoc {
        options.encoding = Charsets.UTF_8.name()
    }
}
