package org.openapitools.api;

import org.openapitools.model.OldSnapshotsManifest;
import org.openapitools.api.PrismLauncherApiService;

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
@Path("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")
@RequestScoped

@Api


@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSCXFCDIServerCodegen", date = "2026-12-04T13:47:45.709257549Z[Etc/UTC]", comments = "Generator version: 7.26.0")

public class PrismLauncherApi  {

  @Context SecurityContext securityContext;

  @Inject PrismLauncherApiService delegate;


    @GET
    
    
    @Produces({ "application/json" })
    @ApiOperation(value = "Get old Minecraft snapshots manifest", notes = "Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.", response = OldSnapshotsManifest.class, tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Old Minecraft snapshots manifest", response = OldSnapshotsManifest.class) })
    public Response getOldMinecraftSnapshots() {
        return delegate.getOldMinecraftSnapshots(securityContext);
    }
}
