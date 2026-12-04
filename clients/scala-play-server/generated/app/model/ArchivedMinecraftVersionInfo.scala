package model

import play.api.libs.json._

/**
  * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
  * @param time Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  * @param releaseTime Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  * @param minecraftArguments Legacy launcher argument template used by older version JSON files.
  * @param additionalProperties Any additional properties this model may have.
  */
@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
case class ArchivedMinecraftVersionInfo(
  id: Option[String],
  `type`: Option[String],
  time: Option[String],
  releaseTime: Option[String],
  assets: Option[String],
  assetIndex: Option[AssetIndex],
  mainClass: Option[String],
  minecraftArguments: Option[String],
  minimumLauncherVersion: Option[Int],
  libraries: Option[List[Library]]
  additionalProperties: Map[String, OasAnyTypeNotMapped]
)

object ArchivedMinecraftVersionInfo {
  implicit lazy val archivedMinecraftVersionInfoJsonFormat: Format[ArchivedMinecraftVersionInfo] = {
    val realJsonFormat = Json.format[ArchivedMinecraftVersionInfo]
    val declaredPropNames = Set("id", "`type`", "time", "releaseTime", "assets", "assetIndex", "mainClass", "minecraftArguments", "minimumLauncherVersion", "libraries")
    
    Format(
      Reads {
        case JsObject(xs) =>
          val declaredProps = xs.filterKeys(declaredPropNames)
          val additionalProps = JsObject(xs -- declaredPropNames)
          val restructuredProps = declaredProps + ("additionalProperties" -> additionalProps)
          val newObj = JsObject(restructuredProps)
          realJsonFormat.reads(newObj)
        case _ =>
          JsError("error.expected.jsobject")
      },
      Writes { archivedMinecraftVersionInfo =>
        val jsObj = realJsonFormat.writes(archivedMinecraftVersionInfo)
        val additionalProps = jsObj.value("additionalProperties").as[JsObject]
        val declaredProps = jsObj - "additionalProperties"
        val newObj = declaredProps ++ additionalProps
        newObj
      }
    )
  }
}

