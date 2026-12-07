plugins {
    id("conventions.java")
    `java-gradle-plugin`
    `maven-publish`
    id("conventions.self-check")
}

gradlePlugin {
    plugins {
        create("conventions") {
            id = "dev.satherov.conventions"
            implementationClass = "dev.satherov.conventions.gradle.ConventionsPlugin"
        }
    }
}

tasks.processResources {
    val versions = mapOf(
        "version" to project.version.toString(),
        "jspecify" to libs.versions.jspecify.get(),
        "errorProne" to libs.versions.error.prone.get(),
        "slf4j" to libs.versions.slf4j.get(),
    )
    inputs.properties(versions)
    filesMatching("**/conventions.properties") {
        expand(versions)
    }
}
