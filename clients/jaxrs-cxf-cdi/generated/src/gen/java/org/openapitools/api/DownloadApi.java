package org.openapitools.api;

import org.openapitools.model.ArchivedMinecraftVersionInfo;
import org.openapitools.api.DownloadApiService;

import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import io.swagger.annotations.*;
import java.io.InputStream;

import org.apache.cxf.jaxrs.ext.PATCH;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;

import java.util.Map;
import java.util.List;
import javax.validation.constraints.*;
import javax.validation.Valid;
@Path("/download/Minecraft-JSONs/{versionJsonId}.json")
@RequestScoped

@Api


@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSCXFCDIServerCodegen", date = "2026-12-04T13:47:45.709257549Z[Etc/UTC]", comments = "Generator version: 7.26.0")

public class DownloadApi  {

  @Context SecurityContext securityContext;

  @Inject DownloadApiService delegate;


    @GET
    
    
    @Produces({ "application/json" })
    @ApiOperation(value = "Get archived Minecraft version info", notes = "Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.", response = ArchivedMinecraftVersionInfo.class, tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Archived Minecraft version metadata", response = ArchivedMinecraftVersionInfo.class),
        @ApiResponse(code = 404, message = "Archived version JSON not found", response = Void.class) })
    public Response getArchivedMinecraftVersionInfo(@ApiParam(value = "Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.",required=true) @PathParam("versionJsonId") String versionJsonId) {
        return delegate.getArchivedMinecraftVersionInfo(versionJsonId, securityContext);
    }
}
