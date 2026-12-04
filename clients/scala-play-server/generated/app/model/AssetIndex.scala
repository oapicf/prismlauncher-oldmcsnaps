package model

import play.api.libs.json._
import java.net.URI

/**
  * Reference to the Minecraft asset index used by the version.
  * @param additionalProperties Any additional properties this model may have.
  */
@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
case class AssetIndex(
  id: Option[String],
  sha1: Option[String],
  size: Option[Long],
  totalSize: Option[Long],
  url: Option[URI]
  additionalProperties: Map[String, OasAnyTypeNotMapped]
)

object AssetIndex {
  implicit lazy val assetIndexJsonFormat: Format[AssetIndex] = {
    val realJsonFormat = Json.format[AssetIndex]
    val declaredPropNames = Set("id", "sha1", "size", "totalSize", "url")
    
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
      Writes { assetIndex =>
        val jsObj = realJsonFormat.writes(assetIndex)
        val additionalProps = jsObj.value("additionalProperties").as[JsObject]
        val declaredProps = jsObj - "additionalProperties"
        val newObj = declaredProps ++ additionalProps
        newObj
      }
    )
  }
}

