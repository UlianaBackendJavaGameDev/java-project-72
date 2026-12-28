plugins {
    application
    id("com.gradleup.shadow") version "8.3.11"
}

group = "hexlet.code.app"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.javalin:javalin:7.0.0")
    implementation("org.slf4j:slf4j-simple:2.0.16")

    // Базы данных
    implementation("com.zaxxer:HikariCP:5.1.0")
    implementation("com.h2database:h2:2.2.224")
    implementation("gg.jte:jte:3.2.5")
    implementation("io.javalin:javalin-rendering-jte:7.3.0")
    implementation("org.postgresql:postgresql:42.7.3")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.20.1")

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

application {
    mainClass.set("hexlet.code.App")
}

tasks.test {
    useJUnitPlatform()
}