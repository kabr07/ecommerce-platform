pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

rootProject.name = "ecommerce-platform"

include(
    "libs:common",
    "libs:events",
    "libs:proto",

    "services:api-gateway",
    "services:auth-service",
    "services:user-service",
    "services:product-service",
    "services:inventory-service",
    "services:order-service",
    "services:notification-service"
)
