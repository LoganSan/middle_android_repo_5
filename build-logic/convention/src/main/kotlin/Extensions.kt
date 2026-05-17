import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

fun Project.libraries(alias: String) =
    extensions.getByType<VersionCatalogsExtension>().named("libs").findLibrary(alias).get()

fun Project.versions(alias: String) =
    extensions.getByType<VersionCatalogsExtension>().named("libs").findVersion(alias).get()