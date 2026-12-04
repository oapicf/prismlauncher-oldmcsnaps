package org.openapitools.server.api.model

import org.openapitools.server.api.model.AssetIndex
import org.openapitools.server.api.model.Library
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ArchivedMinecraftVersionInfo(
    val id: kotlin.String? = null,
    val type: kotlin.String? = null,
    /** Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. */
    val time: kotlin.String? = null,
    /** Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. */
    val releaseTime: kotlin.String? = null,
    val assets: kotlin.String? = null,
    val assetIndex: AssetIndex? = null,
    val mainClass: kotlin.String? = null,
    /** Legacy launcher argument template used by older version JSON files. */
    val minecraftArguments: kotlin.String? = null,
    val minimumLauncherVersion: kotlin.Int? = null,
    val libraries: kotlin.collections.List<Library>? = null
)
