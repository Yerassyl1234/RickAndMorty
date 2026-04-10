import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

internal val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

internal fun VersionCatalog.version(alias: String): String =
    findVersion(alias).get().toString()

internal fun VersionCatalog.intVersion(alias:String):Int=
    version(alias).toInt()

internal fun VersionCatalog.javaVersion(alias:String): JavaVersion =
    JavaVersion.toVersion(version(alias))

internal fun VersionCatalog.jvmTarget(alias: String): JvmTarget =
    JvmTarget.fromTarget(version(alias))