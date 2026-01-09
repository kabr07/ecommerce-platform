plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
    id("com.github.davidmc24.gradle.plugin.avro") version "1.9.1"
}

dependencies {
    implementation(project(":libs:common"))
    implementation(project(":libs:proto"))
    implementation(project(":libs:events"))

    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    implementation("net.devh:grpc-client-spring-boot-starter:2.15.0.RELEASE")
    implementation(platform("io.grpc:grpc-bom:1.68.1"))
    implementation("io.grpc:grpc-api")

    implementation("org.springframework.kafka:spring-kafka")

    // ✅ Avro + Schema Registry
    implementation("org.apache.avro:avro:1.11.3")
    implementation("io.confluent:kafka-avro-serializer:7.6.1")

    implementation("org.springframework.boot:spring-boot-starter-validation")

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("org.postgresql:postgresql")

    implementation("org.flywaydb:flyway-core:11.3.4")
    implementation("org.flywaydb:flyway-database-postgresql:11.3.4")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
avro {
    // Kotlin DSL: используем setter-методы (они публичные)
    setCreateSetters(false)
    setFieldVisibility("PRIVATE")
    setOutputCharacterEncoding("UTF-8")
    setStringType("String")
}


// ✅ Важно: никаких avro { createSetters/stringType/... } — они у тебя конфликтуют с Kotlin DSL
// Плагин и так сгенерит SpecificRecord из src/main/avro/*.avsc
