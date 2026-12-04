package org.openapitools.api

import org.openapitools.model.OldSnapshotsManifest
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
class PrismLauncherApiController() {

    @Operation(
        summary = "Get old Minecraft snapshots manifest",
        operationId = "getOldMinecraftSnapshots",
        description = """Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.""",
        responses = [
            ApiResponse(responseCode = "200", description = "Old Minecraft snapshots manifest", content = [Content(schema = Schema(implementation = OldSnapshotsManifest::class))]) ]
    )
    @RequestMapping(
        method = [RequestMethod.GET],
        // "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"
        value = [PATH_GET_OLD_MINECRAFT_SNAPSHOTS],
        produces = ["application/json"]
    )
    fun getOldMinecraftSnapshots(): ResponseEntity<OldSnapshotsManifest> {
        return ResponseEntity(HttpStatus.NOT_IMPLEMENTED)
    }

    companion object {
        //for your own safety never directly reuse these path definitions in tests
        const val BASE_PATH: String = ""
        const val PATH_GET_OLD_MINECRAFT_SNAPSHOTS: String = "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"
    }
}
