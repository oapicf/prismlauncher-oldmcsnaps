
package org.openapitools.client.model

import java.util.HashMap

case class ArchivedMinecraftVersionInfo (
    _id: Option[String],
    _type: Option[String],
    /* Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. */
    _time: Option[String],
    /* Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. */
    _releaseTime: Option[String],
    _assets: Option[String],
    _assetIndex: Option[AssetIndex],
    _mainClass: Option[String],
    /* Legacy launcher argument template used by older version JSON files. */
    _minecraftArguments: Option[String],
    _minimumLauncherVersion: Option[Integer],
    _libraries: Option[List[Library]]
)
object ArchivedMinecraftVersionInfo {
    def toStringBody(var_id: Object, var_type: Object, var_time: Object, var_releaseTime: Object, var_assets: Object, var_assetIndex: Object, var_mainClass: Object, var_minecraftArguments: Object, var_minimumLauncherVersion: Object, var_libraries: Object) =
        s"""
        | {
        | "id":$var_id,"type":$var_type,"time":$var_time,"releaseTime":$var_releaseTime,"assets":$var_assets,"assetIndex":$var_assetIndex,"mainClass":$var_mainClass,"minecraftArguments":$var_minecraftArguments,"minimumLauncherVersion":$var_minimumLauncherVersion,"libraries":$var_libraries
        | }
        """.stripMargin
}
