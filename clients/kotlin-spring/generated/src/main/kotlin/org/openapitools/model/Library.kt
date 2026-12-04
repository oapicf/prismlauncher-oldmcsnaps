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
 * Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 * @param name Maven-style coordinate of the library.
 * @param downloads 
 * @param natives 
 * @param extract 
 * @param rules 
 */
data class Library(

    @Schema(example = "net.minecraft:launchwrapper:1.5", description = "Maven-style coordinate of the library.")
    @param:JsonProperty("name")
    @get:JsonProperty("name") val name: kotlin.String? = null,

    @field:Valid
    @Schema(description = "")
    @param:JsonProperty("downloads")
    @get:JsonProperty("downloads") val downloads: kotlin.collections.Map<kotlin.String, kotlin.Any>? = null,

    @Schema(description = "")
    @param:JsonProperty("natives")
    @get:JsonProperty("natives") val natives: kotlin.collections.Map<kotlin.String, kotlin.String>? = null,

    @field:Valid
    @Schema(description = "")
    @param:JsonProperty("extract")
    @get:JsonProperty("extract") val extract: kotlin.collections.Map<kotlin.String, kotlin.Any>? = null,

    @Schema(description = "")
    @param:JsonProperty("rules")
    @get:JsonProperty("rules") val rules: kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>? = null
) : kotlin.collections.HashMap<String, kotlin.Any>() {

}

