plugins {
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
}

// Keep Gradle build outputs outside OneDrive to avoid ReadOnly/sync locks and Windows path-length errors.
val localBuildRoot = file("${System.getProperty("user.home")}/.gradle-builds/${rootProject.name}")
subprojects {
    layout.buildDirectory.set(localBuildRoot.resolve(project.name))
}
