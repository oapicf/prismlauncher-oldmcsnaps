package org.openapitools.api;

import org.openapitools.model.ArchivedMinecraftVersionInfo;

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
@Path("/download/Minecraft-JSONs/{versionJsonId}.json")
@Api(description = "the download API")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-04T13:47:52.633378974Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class DownloadApi {

    @GET
    @Produces({ "application/json" })
    @ApiOperation(value = "Get archived Minecraft version info", notes = "Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.", response = ArchivedMinecraftVersionInfo.class, tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Archived Minecraft version metadata", response = ArchivedMinecraftVersionInfo.class),
        @ApiResponse(code = 404, message = "Archived version JSON not found", response = Void.class)
    })
    public Response getArchivedMinecraftVersionInfo(@PathParam("versionJsonId") @ApiParam("Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.") String versionJsonId
) {
        return Response.ok().entity("magic!").build();
    }
}
