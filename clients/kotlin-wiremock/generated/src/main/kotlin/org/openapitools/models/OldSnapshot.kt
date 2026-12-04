@file:Suppress(
    "RemoveRedundantQualifierName",
    "unused",
)

package org.openapitools.models

import com.fasterxml.jackson.annotation.JsonProperty

data class OldSnapshot(
    @field:JsonProperty("id")
    val id: kotlin.String,

    @field:JsonProperty("wiki")
    val wiki: java.net.URI,

    @field:JsonProperty("url")
    val url: java.net.URI,

    @field:JsonProperty("sha1")
    val sha1: kotlin.String,

    @field:JsonProperty("size")
    val propertySize: kotlin.Long,

    @field:JsonProperty("jar")
    val jar: java.net.URI,

)
