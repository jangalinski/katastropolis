plugins {
  alias(libs.plugins.kotlin.jvm)
}

dependencies {
  api(libs.arrow.core)
  api(libs.arrow.cache)
  api(libs.arrow.fx.coroutines)

  // Use JUnit 5 (Jupiter) BOM and engine
  testImplementation(platform("org.junit:junit-bom:6.1.3"))
  testImplementation("org.junit.jupiter:junit-jupiter")
  testImplementation(libs.assertj.core)

  // Mockito Kotlin bindings for idiomatic Kotlin mocks
  testImplementation("org.mockito.kotlin:mockito-kotlin:6.4.0")

  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
  useJUnitPlatform()
}
