package api

import org.openapitools.OpenApiExceptions
import javax.inject.{Inject, Singleton}
import play.api.libs.json._
import play.api.mvc._
import model.ArchivedMinecraftVersionInfo
import model.OldSnapshotsManifest

@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
@Singleton
class DefaultApiController @Inject()(cc: ControllerComponents, api: DefaultApi) extends AbstractController(cc) {
  /**
    * GET /download/Minecraft-JSONs/:versionJsonId.json
    * @param versionJsonId Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
    */
  def getArchivedMinecraftVersionInfo(versionJsonId: String): Action[AnyContent] = Action { request =>
    def executeApi(): ArchivedMinecraftVersionInfo = {
      api.getArchivedMinecraftVersionInfo(versionJsonId)
    }

    val result = executeApi()
    val json = Json.toJson(result)
    Ok(json)
  }

  /**
    * GET /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json
    */
  def getOldMinecraftSnapshots(): Action[AnyContent] = Action { request =>
    def executeApi(): OldSnapshotsManifest = {
      api.getOldMinecraftSnapshots()
    }

    val result = executeApi()
    val json = Json.toJson(result)
    Ok(json)
  }

  private def splitCollectionParam(paramValues: String, collectionFormat: String): List[String] = {
    val splitBy =
      collectionFormat match {
        case "csv" => ",+"
        case "tsv" => "\t+"
        case "ssv" => " +"
        case "pipes" => "|+"
      }

    paramValues.split(splitBy).toList
  }
}
