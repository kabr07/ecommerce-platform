plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    implementation(project(":libs:common"))
    implementation(project(":libs:proto"))

    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    implementation("net.devh:grpc-client-spring-boot-starter:2.15.0.RELEASE")

    // ✅ ВАЖНО: выровнять все io.grpc:* на одну версию
    implementation(platform("io.grpc:grpc-bom:1.68.1"))
    implementation("io.grpc:grpc-api")
    implementation("io.grpc:grpc-core")
    implementation("org.springframework.boot:spring-boot-starter-validation")


    testImplementation("org.springframework.boot:spring-boot-starter-test")
}


