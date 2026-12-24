plugins {
    kotlin("jvm") version "2.5.0"
}

group = "dev.vanderblom.aoc"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.assertj:assertj-core:3.27.7")
}

tasks.test {
    useJUnitPlatform()

    maxHeapSize = "8096m"
}

kotlin {
    jvmToolchain(27)
}