
plugins {
    id("application")
    kotlin("jvm") version Dependencies.KOTLIN
    id("com.google.devtools.ksp") version Dependencies.KSP
}

repositories {
    mavenCentral()
}

group = "de.maaxgr.sample"
version = "latest"

dependencies {
    implementation(kotlin("stdlib"))

    // ktorm
    implementation("org.ktorm:ktorm-core:${Dependencies.KTORM}")
    implementation("org.ktorm:ktorm-support-mysql:${Dependencies.KTORM}")
    implementation("org.ktorm:ktorm-ksp-annotations:${Dependencies.KTORM}")
    ksp("org.ktorm:ktorm-ksp-compiler:${Dependencies.KTORM}")
}

ksp {
    arg("ktorm.dbNamingStrategy", "lower-snake-case")
}

application {
    mainClass.set("de.maaxgr.sample.MainKt")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
