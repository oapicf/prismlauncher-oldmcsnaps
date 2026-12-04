
package org.openapitools.client.model

import java.net.URI
import java.util.HashMap

case class AssetIndex (
    _id: Option[String],
    _sha1: Option[String],
    _size: Option[Long],
    _totalSize: Option[Long],
    _url: Option[URI]
)
object AssetIndex {
    def toStringBody(var_id: Object, var_sha1: Object, var_size: Object, var_totalSize: Object, var_url: Object) =
        s"""
        | {
        | "id":$var_id,"sha1":$var_sha1,"size":$var_size,"totalSize":$var_totalSize,"url":$var_url
        | }
        """.stripMargin
}
