plugins {
    `java-library`
}
dependencies {
    implementation(project(":common"))

    api(libs.jimmer.spring)

    runtimeOnly(libs.mysql.connector)
    annotationProcessor(libs.jimmer.apt)
}

