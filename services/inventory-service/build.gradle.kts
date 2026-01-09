plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    implementation(project(":libs:common"))
    implementation(project(":libs:proto"))
    implementation(project(":libs:events"))


    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    // JPA + Postgres
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("org.postgresql:postgresql")

    // Flyway + Postgres module (фикс Unsupported Database)
    implementation("org.flywaydb:flyway-core:11.3.4")
    implementation("org.flywaydb:flyway-database-postgresql:11.3.4")

    // gRPC server
    implementation("net.devh:grpc-server-spring-boot-starter:2.15.0.RELEASE")
    implementation(platform("io.grpc:grpc-bom:1.68.1"))
    implementation("io.grpc:grpc-stub")
    implementation("io.grpc:grpc-protobuf")


    //Kafka
    implementation("org.springframework.kafka:spring-kafka")

    
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
