plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    implementation(project(":libs:common"))

    // ✅ Gateway = reactive stack (WebFlux/Netty)
    implementation("org.springframework.cloud:spring-cloud-starter-gateway")

    // ✅ Actuator
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
