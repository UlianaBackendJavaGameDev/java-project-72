plugins {
    application
    id("com.gradleup.shadow") version "8.3.0" // Плагин для сборки Fat Jar
}

group = "hexlet.code"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.javalin:javalin:7.0.0") // Javalin 7
    implementation("org.slf4j:slf4j-simple:2.0.16") // Логер

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

application {
    mainClass.set("hexlet.code.App")
}

tasks.test {
    useJUnitPlatform()
}