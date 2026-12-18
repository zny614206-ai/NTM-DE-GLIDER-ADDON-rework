dependencies {
    compileOnly(files("libs/*.jar"))
}

plugins {
    id("java")
    id("net.neoforged.moddev") version "2.0.78"
}

version = "1.0.0"
group = "example.glideraddon"

base {
    archivesName = "glider-addon"
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

neoForge {
    version = "21.1.219"
}

repositories {
    mavenCentral()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}