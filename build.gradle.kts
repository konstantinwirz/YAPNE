plugins {
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "de.kwirz"
version = "1.0"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

javafx {
    version = "25.0.5"
    modules("javafx.controls", "javafx.fxml")
}

dependencies {
    implementation("org.apache.commons:commons-lang3:3.1")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.hamcrest:hamcrest-all:1.3")
}

application {
    mainClass = "de.kwirz.yapne.app.App"
    applicationDefaultJvmArgs = listOf("--enable-native-access=javafx.graphics")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.jar {
    manifest {
        attributes(
            "Main-Class" to application.mainClass,
            "Implementation-Title" to project.name,
            "Implementation-Version" to project.version,
            "Implementation-Vendor" to "Fern-Uni Hagen",
        )
    }
}
