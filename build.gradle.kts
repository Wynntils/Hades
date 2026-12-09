import java.net.URI


plugins {
    java
    `maven-publish`
}

group = "com.wynntils.hades"
version = "0.7.1"

repositories {
    mavenCentral()
}

// Minecraft runs on Java 21; newer bytecode would crash the mod on load (JitPack builds with JDK 17)
tasks.withType<JavaCompile> {
    options.release.set(17)
}

dependencies {
    implementation("io.netty:netty-all:4.2.19.Final") // MC 1.21.11 ships 4.2.7; the mod runs on MC's copy
    implementation("com.google.guava:guava:33.8.0-jre") // MC 1.21.11 ships 33.5.0; the mod runs on MC's copy
}

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = URI("https://maven.pkg.github.com/wynntils/hades")
            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
    publications {
        register<MavenPublication>("gpr") {
            artifactId = "hades"
            from(components["java"])
        }
    }
}