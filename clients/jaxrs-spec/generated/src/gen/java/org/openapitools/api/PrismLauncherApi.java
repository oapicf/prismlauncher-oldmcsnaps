package org.openapitools.api;

import org.openapitools.model.OldSnapshotsManifest;

import javax.ws.rs.*;
import javax.ws.rs.core.Response;

import io.swagger.annotations.*;

import java.io.InputStream;
import java.util.Map;
import java.util.List;
import javax.validation.constraints.*;
import javax.validation.Valid;

/**
* Represents a collection of functions to interact with the API endpoints.
*/
@Path("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")
@Api(description = "the PrismLauncher API")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-04T13:47:52.633378974Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class PrismLauncherApi {

    @GET
    @Produces({ "application/json" })
    @ApiOperation(value = "Get old Minecraft snapshots manifest", notes = "Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.", response = OldSnapshotsManifest.class, tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Old Minecraft snapshots manifest", response = OldSnapshotsManifest.class)
    })
    public Response getOldMinecraftSnapshots() {
        return Response.ok().entity("magic!").build();
    }
}
