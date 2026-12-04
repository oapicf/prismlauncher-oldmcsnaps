
package org.openapitools.client.model

import java.net.URI

case class OldSnapshot (
    /* PrismLauncher's identifier for the Minecraft version. */
    _id: String,
    /* Minecraft Wiki page for the version. */
    _wiki: URI,
    /* URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`. */
    _url: URI,
    /* SHA-1 digest of the archived client JAR. */
    _sha1: String,
    /* Size of the archived client JAR in bytes. */
    _size: Long,
    /* Direct URL of the archived Minecraft client JAR. */
    _jar: URI
)
object OldSnapshot {
    def toStringBody(var_id: Object, var_wiki: Object, var_url: Object, var_sha1: Object, var_size: Object, var_jar: Object) =
        s"""
        | {
        | "id":$var_id,"wiki":$var_wiki,"url":$var_url,"sha1":$var_sha1,"size":$var_size,"jar":$var_jar
        | }
        """.stripMargin
}
