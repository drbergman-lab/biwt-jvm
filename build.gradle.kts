// Root build file — shared config for all subprojects.
// Per-subproject configuration lives in core/build.gradle.kts and qupath-extension/build.gradle.kts.

// `version` comes from gradle.properties, which Gradle applies to every project.
allprojects {
    group = "io.github.drbergmanlab.biwt"
}
