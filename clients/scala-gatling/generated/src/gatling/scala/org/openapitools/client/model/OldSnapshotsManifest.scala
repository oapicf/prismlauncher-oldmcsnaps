
package org.openapitools.client.model


case class OldSnapshotsManifest (
    _oldSnapshots: List[OldSnapshot]
)
object OldSnapshotsManifest {
    def toStringBody(var_oldSnapshots: Object) =
        s"""
        | {
        | "oldSnapshots":$var_oldSnapshots
        | }
        """.stripMargin
}
