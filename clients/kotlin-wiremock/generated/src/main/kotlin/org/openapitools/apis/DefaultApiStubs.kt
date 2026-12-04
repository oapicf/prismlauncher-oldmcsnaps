@file:Suppress(
    "RemoveRedundantQualifierName",
    "UnusedImport",
    "unused",
)

package org.openapitools.apis

import com.fasterxml.jackson.databind.ObjectMapper
import com.github.tomakehurst.wiremock.client.MappingBuilder
import com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder
import com.github.tomakehurst.wiremock.client.WireMock.*
import com.github.tomakehurst.wiremock.matching.StringValuePattern
import org.openapitools.models.*

/**
 * WireMock stub request builder.
 */
open class DefaultApiStubs(private val objectMapper: ObjectMapper) {

    /**
     * Construct a stub for the operation getArchivedMinecraftVersionInfo.
     *
     * @param versionJsonId path parameter versionJsonId pattern.
     * @param configurer configurer for the [MappingBuilder], allowing for arbitrary changes.
     * @return A [GetArchivedMinecraftVersionInfoStubBuilder] to configure the response, and the final [MappingBuilder].
     */
    fun getArchivedMinecraftVersionInfo(versionJsonId: StringValuePattern, configurer: MappingBuilder.() -> MappingBuilder = { this }): GetArchivedMinecraftVersionInfoStubBuilder =
        GetArchivedMinecraftVersionInfoStubBuilder(objectMapper, get(urlPathTemplate("/download/Minecraft-JSONs/{versionJsonId}.json"))
            .withPathParam("versionJsonId", versionJsonId)
            .configurer()
        )

    /**
     * Construct a stub for the operation getOldMinecraftSnapshots.
     *
     * @param configurer configurer for the [MappingBuilder], allowing for arbitrary changes.
     * @return A [GetOldMinecraftSnapshotsStubBuilder] to configure the response, and the final [MappingBuilder].
     */
    fun getOldMinecraftSnapshots(configurer: MappingBuilder.() -> MappingBuilder = { this }): GetOldMinecraftSnapshotsStubBuilder =
        GetOldMinecraftSnapshotsStubBuilder(objectMapper, get(urlPathTemplate("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"))
            .configurer()
        )
}
