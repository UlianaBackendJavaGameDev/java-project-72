plugins{
    application
}
group = "hexlet-code"
version = "1.0-SNAPSHOT"

repositories{
    mavenCentral()
}

dependencies {
    // Javalin - наш веб-фреймворк
    implementation("io.javalin:javalin:6.1.3")

    // Логирование (Javalin требует SLF4J)
    implementation("org.slf4j:slf4j-simple:2.0.12")

    // Для тестов
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

application {
    // Главный класс, который запускает сервер
    mainClass.set("hexlet.code.App")
}

tasks.test {
    useJUnitPlatform()
}