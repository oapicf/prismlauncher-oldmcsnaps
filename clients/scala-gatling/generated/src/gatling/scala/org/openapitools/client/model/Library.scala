
package org.openapitools.client.model

import java.util.HashMap

case class Library (
    /* Maven-style coordinate of the library. */
    _name: Option[String],
    _downloads: Option[Map[String, AnyType]],
    _natives: Option[Map[String, String]],
    _extract: Option[Map[String, AnyType]],
    _rules: Option[List[Map[String, AnyType]]]
)
object Library {
    def toStringBody(var_name: Object, var_downloads: Object, var_natives: Object, var_extract: Object, var_rules: Object) =
        s"""
        | {
        | "name":$var_name,"downloads":$var_downloads,"natives":$var_natives,"extract":$var_extract,"rules":$var_rules
        | }
        """.stripMargin
}
