import arrow.optics.plugin.arrowOptics

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.arrowOptics)
}

repositories {
    mavenCentral()
}

kotlin {
    arrowOptics()
    jvmToolchain(21)
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    implementation(libs.bundles.arrow)
    testImplementation(libs.kotlinTest)
}

tasks.test {
    useJUnitPlatform()
}
