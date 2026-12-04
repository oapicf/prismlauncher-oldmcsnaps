package org.openapitools.server.api.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class OldSnapshot(
    /** PrismLauncher&#39;s identifier for the Minecraft version. */
    val id: kotlin.String,
    /** Minecraft Wiki page for the version. */
    val wiki: java.net.URI,
    /** URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. */
    val url: java.net.URI,
    /** SHA-1 digest of the archived client JAR. */
    val sha1: kotlin.String,
    /** Size of the archived client JAR in bytes. */
    val propertySize: kotlin.Long,
    /** Direct URL of the archived Minecraft client JAR. */
    val jar: java.net.URI
)
