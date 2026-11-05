plugins {
    `java-library`
    `maven-publish`
    id("io.freefair.lombok") version "9.5.0"
    id("com.gradleup.shadow") version "9.6.0"
}

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://jitpack.io")
}

val javaVersion = 25

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaVersion))
}

dependencies {
    implementation("org.jetbrains:annotations:26.1.0")
    api("com.planetrealms:PRCommons-all:0.1-SNAPSHOT")
    api("com.planetrealms:PREvents:0.1-SNAPSHOT")
    compileOnly("net.kyori:adventure-api:4.26.1")
    compileOnly("dev.jorel:commandapi-core:11.2.0")
    testImplementation("org.junit.jupiter:junit-jupiter:5.12.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.12.2")
}

group = "com.planetrealms"
version = "0.1-SNAPSHOT"
description =
    "Project which contains all necessary classes which are used in both backend and proxy code. Mainly used for eventing reasons"

publishing {
    publications {
        create<MavenPublication>("shadow") {
            from(components["shadow"])
            groupId = group.toString()
            // Doing this to fix my local issue where IDE doesn't resolve it correctly in other projects
            artifactId = rootProject.name + "-all"
            version = version.toString()
        }
    }
}

tasks {
    jar {
        enabled = false
    }
    shadowJar {
        archiveClassifier.set("all")
    }

    build {
        dependsOn(shadowJar)
    }

    test {
        useJUnitPlatform()
    }
    compileJava {
        options.encoding = Charsets.UTF_8.name()

        options.release.set(javaVersion)
    }
    javadoc {
        options.encoding = Charsets.UTF_8.name()
    }
}
