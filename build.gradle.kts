plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation("com.squareup.okhttp3:okhttp:+")

    compileOnly("org.projectlombok:lombok:+")
    annotationProcessor("org.projectlombok:lombok:1.+")
    implementation("com.google.code.gson:gson:+")

    //Permet à JAVA de se connecter à une base SQL
    runtimeOnly("com.h2database:h2:2.2.224")

}

tasks.test {
    useJUnitPlatform()
}