plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "2.4.0"
    id("org.jetbrains.intellij.platform") version "2.17.0"
}

group = property("pluginGroup")!!
version = property("pluginVersion")!!

// 统一锁死 Java / Kotlin 编译工具链为 JDK 17
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        intellijIdea("2026.1")
        bundledPlugin("org.jetbrains.plugins.terminal")
    }
}


intellijPlatform {
    pluginConfiguration {
        name.set("agy-terminal")
        ideaVersion {
            sinceBuild.set("261")
            untilBuild.set("261.*")
        }
    }
}