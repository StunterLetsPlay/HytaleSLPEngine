plugins {
    id("java")
    id("maven-publish")
}

group = "slp.hytale"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    compileOnly(files("G:\\Hytale\\install\\release\\package\\game\\latest\\Server\\HytaleServer.jar"))
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])

            groupId = "slp.public.hytale"
            artifactId = "SLPEngine"
            version = "1.0"
        }
    }
}