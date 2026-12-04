@file:Suppress(
    "RemoveRedundantQualifierName",
    "unused",
)

package org.openapitools.models

import com.fasterxml.jackson.annotation.JsonProperty

data class Library(
    @field:JsonProperty("name")
    val name: kotlin.String? = null,

    @field:JsonProperty("downloads")
    val downloads: kotlin.collections.Map<kotlin.String, kotlin.Any>? = null,

    @field:JsonProperty("natives")
    val natives: kotlin.collections.Map<kotlin.String, kotlin.String>? = null,

    @field:JsonProperty("extract")
    val extract: kotlin.collections.Map<kotlin.String, kotlin.Any>? = null,

    @field:JsonProperty("rules")
    val rules: kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>? = null,

)
