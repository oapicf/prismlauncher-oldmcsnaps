package model

import play.api.libs.json._
import java.net.URI

/**
  * Represents the Swagger definition for OldSnapshot.
  * @param id PrismLauncher's identifier for the Minecraft version.
  * @param wiki Minecraft Wiki page for the version.
  * @param url URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
  * @param sha1 SHA-1 digest of the archived client JAR.
  * @param size Size of the archived client JAR in bytes.
  * @param jar Direct URL of the archived Minecraft client JAR.
  */
@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
case class OldSnapshot(
  id: String,
  wiki: URI,
  url: URI,
  sha1: String,
  size: Long,
  jar: URI
)

object OldSnapshot {
  implicit lazy val oldSnapshotJsonFormat: Format[OldSnapshot] = Json.format[OldSnapshot]
}

