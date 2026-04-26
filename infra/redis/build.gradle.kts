plugins{
    `java-library`
}
dependencies {
    implementation(project(":common"))

    api(libs.redisson)
}


