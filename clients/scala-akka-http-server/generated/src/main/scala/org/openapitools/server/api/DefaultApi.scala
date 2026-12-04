package org.openapitools.server.api

import akka.http.scaladsl.server.Directives._
import akka.http.scaladsl.server.Route
import akka.http.scaladsl.model.StatusCodes
import akka.http.scaladsl.marshalling.ToEntityMarshaller
import akka.http.scaladsl.unmarshalling.FromEntityUnmarshaller
import akka.http.scaladsl.unmarshalling.FromStringUnmarshaller
import org.openapitools.server.AkkaHttpHelper._
import org.openapitools.server.model.ArchivedMinecraftVersionInfo
import org.openapitools.server.model.OldSnapshotsManifest


class DefaultApi(
    defaultService: DefaultApiService,
    defaultMarshaller: DefaultApiMarshaller
) {

  
  import defaultMarshaller._

  lazy val route: Route =
    path("download" / "Minecraft-JSONs" / "{versionJsonId}.json") { (versionJsonId) => 
      get {  
            defaultService.getArchivedMinecraftVersionInfo(versionJsonId = versionJsonId)
      }
    } ~
    path("PrismLauncher" / "meta" / "main" / "meta" / "common" / "mojang-minecraft-old-snapshots.json") { 
      get {  
            defaultService.getOldMinecraftSnapshots()
      }
    }
}


trait DefaultApiService {

  def getArchivedMinecraftVersionInfo200(responseArchivedMinecraftVersionInfo: ArchivedMinecraftVersionInfo)(implicit toEntityMarshallerArchivedMinecraftVersionInfo: ToEntityMarshaller[ArchivedMinecraftVersionInfo]): Route =
    complete((200, responseArchivedMinecraftVersionInfo))
  def getArchivedMinecraftVersionInfo404: Route =
    complete((404, "Archived version JSON not found"))
  /**
   * Code: 200, Message: Archived Minecraft version metadata, DataType: ArchivedMinecraftVersionInfo
   * Code: 404, Message: Archived version JSON not found
   */
  def getArchivedMinecraftVersionInfo(versionJsonId: String)
      (implicit toEntityMarshallerArchivedMinecraftVersionInfo: ToEntityMarshaller[ArchivedMinecraftVersionInfo]): Route

  def getOldMinecraftSnapshots200(responseOldSnapshotsManifest: OldSnapshotsManifest)(implicit toEntityMarshallerOldSnapshotsManifest: ToEntityMarshaller[OldSnapshotsManifest]): Route =
    complete((200, responseOldSnapshotsManifest))
  /**
   * Code: 200, Message: Old Minecraft snapshots manifest, DataType: OldSnapshotsManifest
   */
  def getOldMinecraftSnapshots()
      (implicit toEntityMarshallerOldSnapshotsManifest: ToEntityMarshaller[OldSnapshotsManifest]): Route

}

trait DefaultApiMarshaller {


  implicit def toEntityMarshallerOldSnapshotsManifest: ToEntityMarshaller[OldSnapshotsManifest]

  implicit def toEntityMarshallerArchivedMinecraftVersionInfo: ToEntityMarshaller[ArchivedMinecraftVersionInfo]

}

