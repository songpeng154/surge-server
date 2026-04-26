dependencies {
    implementation(project(":common"))
    implementation(project(":infra:orm"))
    implementation(project(":infra:redis"))
    implementation(project(":infra:translation"))

    annotationProcessor(libs.jimmer.apt)
}