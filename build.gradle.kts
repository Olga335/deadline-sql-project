plugins {
    id("java")
}

group = "ru.netology"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("com.codeborne:selenide:7.0.4")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testImplementation("commons-dbutils:commons-dbutils:1.8.1")
    testImplementation("com.mysql:mysql-connector-j:8.2.0")
}

tasks.test {
    useJUnitPlatform()

}