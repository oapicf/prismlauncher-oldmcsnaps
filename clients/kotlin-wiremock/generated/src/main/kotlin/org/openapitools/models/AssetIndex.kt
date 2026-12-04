@file:Suppress(
    "RemoveRedundantQualifierName",
    "unused",
)

package org.openapitools.models

import com.fasterxml.jackson.annotation.JsonProperty

data class AssetIndex(
    @field:JsonProperty("id")
    val id: kotlin.String? = null,

    @field:JsonProperty("sha1")
    val sha1: kotlin.String? = null,

    @field:JsonProperty("size")
    val propertySize: kotlin.Long? = null,

    @field:JsonProperty("totalSize")
    val totalSize: kotlin.Long? = null,

    @field:JsonProperty("url")
    val url: java.net.URI? = null,

)
