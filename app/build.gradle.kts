plugins {
    alias(libs.plugins.springboot)
}
dependencies {
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.configuration.processor)

    implementation(project(":common"))

    implementation(project(":infra:orm"))
    implementation(project(":infra:redis"))
    implementation(project(":infra:json"))
    implementation(project(":infra:translation"))
    implementation(project(":infra:doc"))

    implementation(project(":modules:system"))
}

tasks.getByName<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
    archiveFileName.set("surge-server-exec.jar")
}