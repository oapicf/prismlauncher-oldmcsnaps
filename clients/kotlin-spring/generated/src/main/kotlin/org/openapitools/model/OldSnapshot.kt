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
 * 
 * @param id PrismLauncher's identifier for the Minecraft version.
 * @param wiki Minecraft Wiki page for the version.
 * @param url URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
 * @param sha1 SHA-1 digest of the archived client JAR.
 * @param propertySize Size of the archived client JAR in bytes.
 * @param jar Direct URL of the archived Minecraft client JAR.
 */
data class OldSnapshot(

    @Schema(example = "b1_9-pre3", required = true, description = "PrismLauncher's identifier for the Minecraft version.")
    @param:JsonProperty("id", required = true)
    @get:JsonProperty("id", required = true) val id: kotlin.String,

    @field:Valid
    @Schema(example = "https://minecraft.wiki/w/Java_Edition_b1.9-pre3", required = true, description = "Minecraft Wiki page for the version.")
    @param:JsonProperty("wiki", required = true)
    @get:JsonProperty("wiki", required = true) val wiki: java.net.URI,

    @field:Valid
    @Schema(example = "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json", required = true, description = "URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.")
    @param:JsonProperty("url", required = true)
    @get:JsonProperty("url", required = true) val url: java.net.URI,

    @get:Pattern(regexp="^[0-9a-fA-F]{40}$")
    @Schema(example = "5b7fe76a602b7511c97740e36dc25040ccb6e76b", required = true, description = "SHA-1 digest of the archived client JAR.")
    @param:JsonProperty("sha1", required = true)
    @get:JsonProperty("sha1", required = true) val sha1: kotlin.String,

    @get:Min(value=0L)
    @Schema(example = "2087104", required = true, description = "Size of the archived client JAR in bytes.")
    @param:JsonProperty("size", required = true)
    @get:JsonProperty("size", required = true) val propertySize: kotlin.Long,

    @field:Valid
    @Schema(example = "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar", required = true, description = "Direct URL of the archived Minecraft client JAR.")
    @param:JsonProperty("jar", required = true)
    @get:JsonProperty("jar", required = true) val jar: java.net.URI
) {

}

