plugins {
    kotlin("jvm") version "2.3.20"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://cache-redirector.jetbrains.com/intellij-dependencies")
    maven("https://www.jetbrains.com/intellij-repository/releases")
    maven("https://www.jetbrains.com/intellij-repository/snapshots")
    maven("https://download.jetbrains.com/teamcity-repository")
    maven("https://cache-redirector.jetbrains.com/packages.jetbrains.team/maven/p/grazi/grazie-platform-public")
}

dependencies {
    val starterVersion = "252.28539.54"

    testImplementation(platform("org.junit:junit-bom:5.12.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    testImplementation("com.jetbrains.intellij.tools:ide-starter-squashed:$starterVersion")
    testImplementation("com.jetbrains.intellij.tools:ide-starter-junit5:$starterVersion")
    testImplementation("com.jetbrains.intellij.tools:ide-performance-testing-commands:$starterVersion")
    testImplementation("com.jetbrains.intellij.tools:ide-starter-driver:$starterVersion")
    testImplementation("com.jetbrains.intellij.driver:driver-client:$starterVersion")
    testImplementation("com.jetbrains.intellij.driver:driver-sdk:$starterVersion")
    testImplementation("com.jetbrains.intellij.driver:driver-model:$starterVersion")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()

    testLogging {
        events("passed", "skipped", "failed", "standardOut", "standardError")
    }
}
