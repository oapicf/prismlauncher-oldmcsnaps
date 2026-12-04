package org.openapitools.model

import java.util.Objects
import com.fasterxml.jackson.annotation.JsonProperty
import org.openapitools.model.AssetIndex
import org.openapitools.model.Library
import javax.validation.constraints.DecimalMax
import javax.validation.constraints.DecimalMin
import javax.validation.constraints.Email
import javax.validation.constraints.Max
import javax.validation.constraints.Min
import javax.validation.constraints.NotNull
import javax.validation.constraints.Pattern
import javax.validation.constraints.Size
import javax.validation.Valid
import io.swagger.v3.oas.annotations.media.Schema

/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 * @param id 
 * @param type 
 * @param time Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
 * @param releaseTime Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
 * @param assets 
 * @param assetIndex 
 * @param mainClass 
 * @param minecraftArguments Legacy launcher argument template used by older version JSON files.
 * @param minimumLauncherVersion 
 * @param libraries 
 */
data class ArchivedMinecraftVersionInfo(

    @Schema(example = "b1.9-pre3", description = "")
    @param:JsonProperty("id")
    @get:JsonProperty("id") val id: kotlin.String? = null,

    @Schema(example = "snapshot", description = "")
    @param:JsonProperty("type")
    @get:JsonProperty("type") val type: kotlin.String? = null,

    @Schema(example = "2011-10-06", description = "Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.")
    @param:JsonProperty("time")
    @get:JsonProperty("time") val time: kotlin.String? = null,

    @Schema(example = "2011-10-06", description = "Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.")
    @param:JsonProperty("releaseTime")
    @get:JsonProperty("releaseTime") val releaseTime: kotlin.String? = null,

    @Schema(example = "pre-1.6", description = "")
    @param:JsonProperty("assets")
    @get:JsonProperty("assets") val assets: kotlin.String? = null,

    @field:Valid
    @Schema(description = "")
    @param:JsonProperty("assetIndex")
    @get:JsonProperty("assetIndex") val assetIndex: AssetIndex? = null,

    @Schema(example = "net.minecraft.launchwrapper.Launch", description = "")
    @param:JsonProperty("mainClass")
    @get:JsonProperty("mainClass") val mainClass: kotlin.String? = null,

    @Schema(description = "Legacy launcher argument template used by older version JSON files.")
    @param:JsonProperty("minecraftArguments")
    @get:JsonProperty("minecraftArguments") val minecraftArguments: kotlin.String? = null,

    @Schema(example = "4", description = "")
    @param:JsonProperty("minimumLauncherVersion")
    @get:JsonProperty("minimumLauncherVersion") val minimumLauncherVersion: kotlin.Int? = null,

    @field:Valid
    @Schema(description = "")
    @param:JsonProperty("libraries")
    @get:JsonProperty("libraries") val libraries: kotlin.collections.List<Library>? = null
) : kotlin.collections.HashMap<String, kotlin.Any>() {

}

