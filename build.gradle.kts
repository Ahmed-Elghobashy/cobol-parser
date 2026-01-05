import org.jetbrains.grammarkit.tasks.GenerateLexerTask
import org.jetbrains.grammarkit.tasks.GenerateParserTask

plugins {
    kotlin("jvm") version "1.9.24"
    id("org.jetbrains.intellij") version "1.17.4"
    id("org.jetbrains.grammarkit") version "2022.3.2"
}

group = "com.example"
version = "0.0.1"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(17)
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions.jvmTarget = "17"
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(17)
}

intellij {
    version.set("2023.2")
    type.set("IC")
}

grammarKit {
    jflexRelease.set("1.9.1")
    grammarKitRelease.set("2022.3.2")
}

sourceSets {
    main {
        java.srcDirs("src/main/gen")
    }
}

val generateMiniCobolLexer = tasks.register<GenerateLexerTask>("generateMiniCobolLexer") {
    sourceFile.set(file("src/main/grammars/MiniCobol.flex"))
    targetDir.set("src/main/gen/com/example/minicobol/lexer")
    targetClass.set("MiniCobolLexer")
    purgeOldFiles.set(true)
}

val generateMiniCobolParser = tasks.register<GenerateParserTask>("generateMiniCobolParser") {
    sourceFile.set(file("src/main/grammars/MiniCobol.bnf"))
    targetRoot.set("src/main/gen")
    pathToParser.set("com/example/minicobol/parser/MiniCobolParser.java")
    pathToPsiRoot.set("com/example/minicobol/psi")
    purgeOldFiles.set(true)
}

tasks.named("compileKotlin") {
    dependsOn(generateMiniCobolLexer)
    dependsOn(generateMiniCobolParser)
}

tasks.named("compileJava") {
    dependsOn(generateMiniCobolLexer)
    dependsOn(generateMiniCobolParser)
}
