package org.openapitools.server.api.model

import org.openapitools.server.api.model.OldSnapshot
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class OldSnapshotsManifest(
    val oldSnapshots: kotlin.collections.List<OldSnapshot>
)
