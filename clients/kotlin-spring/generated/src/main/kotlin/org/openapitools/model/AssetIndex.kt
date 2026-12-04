package org.openapitools.model

import java.util.Objects
import com.fasterxml.jackson.annotation.JsonProperty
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
 * Reference to the Minecraft asset index used by the version.
 * @param id 
 * @param sha1 
 * @param propertySize 
 * @param totalSize 
 * @param url 
 */
data class AssetIndex(

    @Schema(example = "pre-1.6", description = "")
    @param:JsonProperty("id")
    @get:JsonProperty("id") val id: kotlin.String? = null,

    @get:Pattern(regexp="^[0-9a-fA-F]{40}$")
    @Schema(example = "4759bad2824e419da9db32861fcdc3a274336532", description = "")
    @param:JsonProperty("sha1")
    @get:JsonProperty("sha1") val sha1: kotlin.String? = null,

    @get:Min(value=0L)
    @Schema(example = "73813", description = "")
    @param:JsonProperty("size")
    @get:JsonProperty("size") val propertySize: kotlin.Long? = null,

    @get:Min(value=0L)
    @Schema(example = "49381897", description = "")
    @param:JsonProperty("totalSize")
    @get:JsonProperty("totalSize") val totalSize: kotlin.Long? = null,

    @field:Valid
    @Schema(example = "https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json", description = "")
    @param:JsonProperty("url")
    @get:JsonProperty("url") val url: java.net.URI? = null
) : kotlin.collections.HashMap<String, kotlin.Any>() {

}

