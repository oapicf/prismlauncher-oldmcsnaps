package org.openapitools.server.api.api

import jakarta.inject.Inject
import jakarta.inject.Singleton
import jakarta.validation.Valid
import jakarta.validation.constraints.DecimalMax
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import misk.web.actions.WebAction
import misk.web.interceptors.LogRequestResponse
import misk.web.Delete
import misk.web.Description
import misk.web.Get
import misk.web.HttpCall
import misk.web.Patch
import misk.web.PathParam
import misk.web.Post
import misk.web.Put
import misk.web.QueryParam
import misk.web.RequestBody
import misk.web.RequestContentType
import misk.web.RequestHeader
import misk.web.Response
import misk.web.ResponseContentType
import misk.web.mediatype.MediaTypes
import org.openapitools.server.api.model.ArchivedMinecraftVersionInfo
import org.openapitools.server.api.model.OldSnapshotsManifest

/**
* @TODO("Fill out implementation")
*/
@Singleton
class DefaultApiAction @Inject constructor(
) : WebAction {

    @Get("/download/Minecraft-JSONs/{versionJsonId}.json")
    @Description("Get archived Minecraft version info")
    @ResponseContentType(MediaTypes.APPLICATION_JSON)
    @LogRequestResponse(bodySampling = 1.0, errorBodySampling = 1.0)
    fun getArchivedMinecraftVersionInfo(
        @PathParam("versionJsonId") versionJsonId: kotlin.String
    ): ArchivedMinecraftVersionInfo {
        TODO()
    }

    @Get("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")
    @Description("Get old Minecraft snapshots manifest")
    @ResponseContentType(MediaTypes.APPLICATION_JSON)
    @LogRequestResponse(bodySampling = 1.0, errorBodySampling = 1.0)
    fun getOldMinecraftSnapshots(
    ): OldSnapshotsManifest {
        TODO()
    }
}
