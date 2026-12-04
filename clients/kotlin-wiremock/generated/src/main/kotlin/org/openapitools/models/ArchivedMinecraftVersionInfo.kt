@file:Suppress(
    "RemoveRedundantQualifierName",
    "unused",
)

package org.openapitools.models

import com.fasterxml.jackson.annotation.JsonProperty

data class ArchivedMinecraftVersionInfo(
    @field:JsonProperty("id")
    val id: kotlin.String? = null,

    @field:JsonProperty("type")
    val type: kotlin.String? = null,

    @field:JsonProperty("time")
    val time: kotlin.String? = null,

    @field:JsonProperty("releaseTime")
    val releaseTime: kotlin.String? = null,

    @field:JsonProperty("assets")
    val assets: kotlin.String? = null,

    @field:JsonProperty("assetIndex")
    val assetIndex: AssetIndex? = null,

    @field:JsonProperty("mainClass")
    val mainClass: kotlin.String? = null,

    @field:JsonProperty("minecraftArguments")
    val minecraftArguments: kotlin.String? = null,

    @field:JsonProperty("minimumLauncherVersion")
    val minimumLauncherVersion: kotlin.Int? = null,

    @field:JsonProperty("libraries")
    val libraries: kotlin.collections.List<Library>? = null,

)
