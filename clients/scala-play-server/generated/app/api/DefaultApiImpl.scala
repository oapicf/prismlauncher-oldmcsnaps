package api

import model.ArchivedMinecraftVersionInfo
import model.OldSnapshotsManifest

/**
  * Provides a default implementation for [[DefaultApi]].
  */
@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
class DefaultApiImpl extends DefaultApi {
  /**
    * @inheritdoc
    */
  override def getArchivedMinecraftVersionInfo(versionJsonId: String): ArchivedMinecraftVersionInfo = {
    // TODO: Implement better logic

    ArchivedMinecraftVersionInfo(None, None, None, None, None, None, None, None, None, None, Map.empty)
  }

  /**
    * @inheritdoc
    */
  override def getOldMinecraftSnapshots(): OldSnapshotsManifest = {
    // TODO: Implement better logic

    OldSnapshotsManifest(List.empty[OldSnapshot])
  }
}
