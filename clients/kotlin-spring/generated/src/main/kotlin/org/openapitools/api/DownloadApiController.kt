package org.openapitools.api

import org.openapitools.model.ArchivedMinecraftVersionInfo
import io.swagger.v3.oas.annotations.*
import io.swagger.v3.oas.annotations.enums.*
import io.swagger.v3.oas.annotations.media.*
import io.swagger.v3.oas.annotations.responses.*
import io.swagger.v3.oas.annotations.security.*
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity

import org.springframework.web.bind.annotation.*
import org.springframework.validation.annotation.Validated
import org.springframework.web.context.request.NativeWebRequest
import org.springframework.beans.factory.annotation.Autowired

import javax.validation.Valid
import javax.validation.constraints.DecimalMax
import javax.validation.constraints.DecimalMin
import javax.validation.constraints.Email
import javax.validation.constraints.Max
import javax.validation.constraints.Min
import javax.validation.constraints.NotNull
import javax.validation.constraints.Pattern
import javax.validation.constraints.Size

import kotlin.collections.List
import kotlin.collections.Map

@RestController
@Validated
@RequestMapping("\${api.base-path:}")
class DownloadApiController() {

    @Operation(
        summary = "Get archived Minecraft version info",
        operationId = "getArchivedMinecraftVersionInfo",
        description = """Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.""",
        responses = [
            ApiResponse(responseCode = "200", description = "Archived Minecraft version metadata", content = [Content(schema = Schema(implementation = ArchivedMinecraftVersionInfo::class))]),
            ApiResponse(responseCode = "404", description = "Archived version JSON not found") ]
    )
    @RequestMapping(
        method = [RequestMethod.GET],
        // "/download/Minecraft-JSONs/{versionJsonId}.json"
        value = [PATH_GET_ARCHIVED_MINECRAFT_VERSION_INFO],
        produces = ["application/json"]
    )
    fun getArchivedMinecraftVersionInfo(
        @Parameter(description = "Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.", required = true) @PathVariable("versionJsonId") versionJsonId: kotlin.String
    ): ResponseEntity<ArchivedMinecraftVersionInfo> {
        return ResponseEntity(HttpStatus.NOT_IMPLEMENTED)
    }

    companion object {
        //for your own safety never directly reuse these path definitions in tests
        const val BASE_PATH: String = ""
        const val PATH_GET_ARCHIVED_MINECRAFT_VERSION_INFO: String = "/download/Minecraft-JSONs/{versionJsonId}.json"
    }
}
