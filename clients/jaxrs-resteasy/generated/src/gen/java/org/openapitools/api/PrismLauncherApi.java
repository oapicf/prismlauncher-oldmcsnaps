package org.openapitools.api;

import org.openapitools.model.*;
import org.openapitools.api.PrismLauncherApiService;

import io.swagger.annotations.ApiParam;
import io.swagger.jaxrs.*;

import org.openapitools.model.OldSnapshotsManifest;

import java.util.Map;
import java.util.List;
import org.openapitools.api.NotFoundException;

import java.io.InputStream;

import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.*;
import javax.inject.Inject;

import javax.validation.constraints.*;
import javax.validation.Valid;

@Path("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")


@io.swagger.annotations.Api(description = "the PrismLauncher API")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaResteasyServerCodegen", date = "2026-12-04T13:47:49.931211968Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class PrismLauncherApi  {

    @Inject PrismLauncherApiService service;

    @GET
    
    
    @Produces({ "application/json" })
    @io.swagger.annotations.ApiOperation(value = "Get old Minecraft snapshots manifest", notes = "Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.", response = OldSnapshotsManifest.class, tags={  })
    @io.swagger.annotations.ApiResponses(value = { 
        @io.swagger.annotations.ApiResponse(code = 200, message = "Old Minecraft snapshots manifest", response = OldSnapshotsManifest.class) })
    public Response getOldMinecraftSnapshots(@Context SecurityContext securityContext)
    throws NotFoundException {
        return service.getOldMinecraftSnapshots(securityContext);
    }
}
