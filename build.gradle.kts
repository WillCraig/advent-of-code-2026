// ARCHIVE / home-only layout — NOT the work workflow. The standalone/
// single-file DayNNStandalone.java files are the primary workflow and the
// single source of truth (see README.md). Do not develop new days here
// unless you are deliberately reviving the Gradle layout at home.

plugins {
    application
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    // ./gradlew run -Pday=1
    val day = (findProperty("day") as String?) ?: "1"
    val padded = day.padStart(2, '0')
    mainClass.set("aoc.day$padded.Day$padded")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
    }
}
