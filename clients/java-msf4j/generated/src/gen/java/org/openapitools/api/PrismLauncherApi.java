package org.openapitools.api;

import org.openapitools.model.*;
import org.openapitools.api.PrismLauncherApiService;
import org.openapitools.api.factories.PrismLauncherApiServiceFactory;

import io.swagger.annotations.ApiParam;
import io.swagger.jaxrs.*;

import org.openapitools.model.OldSnapshotsManifest;

import java.util.List;
import org.openapitools.api.NotFoundException;

import java.io.InputStream;

import org.wso2.msf4j.formparam.FormDataParam;
import org.wso2.msf4j.formparam.FileInfo;

import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.*;

@Path("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")


@io.swagger.annotations.Api(description = "the PrismLauncher API")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaMSF4JServerCodegen", date = "2026-12-04T13:47:34.802083128Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class PrismLauncherApi  {
   private final PrismLauncherApiService delegate = PrismLauncherApiServiceFactory.getPrismLauncherApi();

    @GET
    
    
    @Produces({ "application/json" })
    @io.swagger.annotations.ApiOperation(value = "Get old Minecraft snapshots manifest", notes = "Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.", response = OldSnapshotsManifest.class, tags={  })
    @io.swagger.annotations.ApiResponses(value = { 
        @io.swagger.annotations.ApiResponse(code = 200, message = "Old Minecraft snapshots manifest", response = OldSnapshotsManifest.class) })
    public Response getOldMinecraftSnapshots()
    throws NotFoundException {
        return delegate.getOldMinecraftSnapshots();
    }
}
