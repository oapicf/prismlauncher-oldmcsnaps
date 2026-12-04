@file:Suppress(
    "RemoveRedundantQualifierName",
    "unused",
)

package org.openapitools.models

import com.fasterxml.jackson.annotation.JsonProperty

data class OldSnapshotsManifest(
    @field:JsonProperty("old_snapshots")
    val oldSnapshots: kotlin.collections.List<OldSnapshot>,

)
