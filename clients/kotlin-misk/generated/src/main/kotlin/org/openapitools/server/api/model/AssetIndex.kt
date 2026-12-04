package org.openapitools.server.api.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AssetIndex(
    val id: kotlin.String? = null,
    val sha1: kotlin.String? = null,
    val propertySize: kotlin.Long? = null,
    val totalSize: kotlin.Long? = null,
    val url: java.net.URI? = null
)
