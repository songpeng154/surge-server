plugins {
    `java-library`
}

dependencies {
    api(libs.spring.boot.starter.web)
    api(libs.spring.boot.starter.test)
    api(libs.spring.boot.starter.validation)

    implementation(libs.jimmer.spring)
}
