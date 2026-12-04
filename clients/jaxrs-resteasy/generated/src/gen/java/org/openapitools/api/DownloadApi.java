package org.openapitools.api;

import org.openapitools.model.*;
import org.openapitools.api.DownloadApiService;

import io.swagger.annotations.ApiParam;
import io.swagger.jaxrs.*;

import org.openapitools.model.ArchivedMinecraftVersionInfo;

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

@Path("/download/Minecraft-JSONs/{versionJsonId}.json")


@io.swagger.annotations.Api(description = "the download API")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaResteasyServerCodegen", date = "2026-12-04T13:47:49.931211968Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class DownloadApi  {

    @Inject DownloadApiService service;

    @GET
    
    
    @Produces({ "application/json" })
    @io.swagger.annotations.ApiOperation(value = "Get archived Minecraft version info", notes = "Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.", response = ArchivedMinecraftVersionInfo.class, tags={  })
    @io.swagger.annotations.ApiResponses(value = { 
        @io.swagger.annotations.ApiResponse(code = 200, message = "Archived Minecraft version metadata", response = ArchivedMinecraftVersionInfo.class),
        
        @io.swagger.annotations.ApiResponse(code = 404, message = "Archived version JSON not found", response = Void.class) })
    public Response getArchivedMinecraftVersionInfo( @PathParam("versionJsonId") String versionJsonId,@Context SecurityContext securityContext)
    throws NotFoundException {
        return service.getArchivedMinecraftVersionInfo(versionJsonId,securityContext);
    }
}
