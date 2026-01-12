plugins {
    kotlin("jvm") version "1.9.22"
    kotlin("plugin.serialization") version "1.9.22"
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

// TODO: Update these for your plugin
group = "com.example"
version = "1.0.0"

val pluginName = "my-hytale-plugin"

repositories {
    mavenCentral()
    // TODO: Add Hytale's maven repository when available
    // maven("https://maven.hytale.com/releases")
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.2")

    // TODO: Add Hytale API dependency when available
    // compileOnly("com.hytale:hytale-api:1.0.0")
}

kotlin {
    jvmToolchain(17)
}

tasks.jar {
    manifest {
        attributes(
            "Implementation-Title" to pluginName,
            "Implementation-Version" to project.version
        )
    }
}

tasks.shadowJar {
    archiveBaseName.set(pluginName)
    archiveClassifier.set("")
    archiveVersion.set(project.version.toString())
}

tasks.build {
    dependsOn(tasks.shadowJar)
}
