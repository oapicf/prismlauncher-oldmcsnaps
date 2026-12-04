package api

import play.api.libs.json._
import model.ArchivedMinecraftVersionInfo
import model.OldSnapshotsManifest

@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
trait DefaultApi {
  /**
    * Get archived Minecraft version info
    * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
    * @param versionJsonId Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
    */
  def getArchivedMinecraftVersionInfo(versionJsonId: String): ArchivedMinecraftVersionInfo

  /**
    * Get old Minecraft snapshots manifest
    * Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
    */
  def getOldMinecraftSnapshots(): OldSnapshotsManifest
}
