plugins {
  java
  application

  id("org.openjfx.javafxplugin") version "0.1.0"
  id("org.beryx.jlink") version "4.2.0"
  kotlin("jvm")
}

group = "org.ceirosdev.bank"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

val junitVersion = "5.12.1"

java {
  toolchain {
    languageVersion.set(JavaLanguageVersion.of(26))
  }
}

tasks.withType<JavaCompile> {
  options.encoding = "UTF-8"
}

application {
  mainModule.set("org.ceirosdev.bank.bank")
  mainClass.set("org.ceirosdev.bank.bank.HelloApplication")
}

javafx {
  version = "26.0.2"
  modules = listOf(
    "javafx.controls",
    "javafx.fxml"
  )
}

dependencies {
  implementation("org.controlsfx:controlsfx:11.2.1")
  implementation("org.kordamp.bootstrapfx:bootstrapfx-core:0.4.0")

  testImplementation("org.junit.jupiter:junit-jupiter-api:$junitVersion")
  testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:$junitVersion")
  testImplementation(kotlin("test"))
}

tasks.withType<Test> {
  useJUnitPlatform()
}

jlink {
  imageZip.set(
    layout.buildDirectory.file(
      "distributions/app-${javafx.platform.classifier}.zip"
    )
  )

  options.set(
    listOf(
      "--strip-debug",
      "--compress", "2",
      "--no-header-files",
      "--no-man-pages"
    )
  )

  launcher {
    name = "app"
  }
}

tasks.withType<JavaExec>().configureEach {
  jvmArgs("--enable-native-access=javafx.graphics")
}