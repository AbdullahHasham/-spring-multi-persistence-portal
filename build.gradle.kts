plugins {
    id ("java")
    id ("application")
    id("org.springframework.boot") version "3.3.4"
    id("io.spring.dependency-management") version "1.1.6"
}
application{
    mainClass="be.kdg.programming3.project.StartApplication"
}

group = "be.kdg.programming3.project"
version = "0.0.1-SNAPSHOT"

//java {
//    toolchain {
//        languageVersion = JavaLanguageVersion.of(21)
//    }
//}
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("org.webjars:bootstrap:5.3.2")
    implementation("org.webjars:webjars-locator-core:0.48")
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-jdbc")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    runtimeOnly("com.h2database:h2")
    runtimeOnly("org.postgresql:postgresql")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

}

tasks.getByName( "bootRun",JavaExec::class){
    standardInput=System.`in`
}
tasks.getByName( "run",JavaExec::class){
    standardInput=System.`in`
}
tasks.getByName( "bootTestRun",JavaExec::class){
    standardInput=System.`in`
}

tasks.withType<Test> {
    useJUnitPlatform()
}

