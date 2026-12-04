package org.openapitools.server.api.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Library(
    /** Maven-style coordinate of the library. */
    val name: kotlin.String? = null,
    val downloads: kotlin.collections.Map<kotlin.String, kotlin.Any>? = null,
    val natives: kotlin.collections.Map<kotlin.String, kotlin.String>? = null,
    val extract: kotlin.collections.Map<kotlin.String, kotlin.Any>? = null,
    val rules: kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>? = null
)
