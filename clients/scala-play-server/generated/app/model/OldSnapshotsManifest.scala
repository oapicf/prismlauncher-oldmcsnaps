package model

import play.api.libs.json._

/**
  * Represents the Swagger definition for OldSnapshotsManifest.
  */
@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
case class OldSnapshotsManifest(
  oldSnapshots: List[OldSnapshot]
)

object OldSnapshotsManifest {
  implicit lazy val oldSnapshotsManifestJsonFormat: Format[OldSnapshotsManifest] = Json.format[OldSnapshotsManifest]
}

