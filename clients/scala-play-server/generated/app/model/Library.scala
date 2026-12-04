package model

import play.api.libs.json._

/**
  * Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
  * @param name Maven-style coordinate of the library.
  * @param additionalProperties Any additional properties this model may have.
  */
@javax.annotation.Generated(value = Array("org.openapitools.codegen.languages.ScalaPlayFrameworkServerCodegen"), date = "2026-12-04T13:49:22.852430351Z[Etc/UTC]", comments = "Generator version: 7.26.0")
case class Library(
  name: Option[String],
  downloads: Option[Map[String, OasAnyTypeNotMapped]],
  natives: Option[Map[String, String]],
  extract: Option[Map[String, OasAnyTypeNotMapped]],
  rules: Option[List[Map[String, OasAnyTypeNotMapped]]]
  additionalProperties: Map[String, OasAnyTypeNotMapped]
)

object Library {
  implicit lazy val libraryJsonFormat: Format[Library] = {
    val realJsonFormat = Json.format[Library]
    val declaredPropNames = Set("name", "downloads", "natives", "extract", "rules")
    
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
      Writes { library =>
        val jsObj = realJsonFormat.writes(library)
        val additionalProps = jsObj.value("additionalProperties").as[JsObject]
        val declaredProps = jsObj - "additionalProperties"
        val newObj = declaredProps ++ additionalProps
        newObj
      }
    )
  }
}

