package org.openapitools.api;

import org.openapitools.model.ArchivedMinecraftVersionInfo;
import org.openapitools.model.OldSnapshotsManifest;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.MediaType;
import org.apache.cxf.jaxrs.ext.multipart.*;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.ApiResponse;
import io.swagger.jaxrs.PATCH;
import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * PrismLauncher Old Minecraft Snapshots
 *
 * <p>SDK-friendly OpenAPI description for PrismLauncher's old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.
 *
 */
@Path("")
@Api(value = "/", description = "")
public interface DefaultApi  {

    /**
     * Get archived Minecraft version info
     *
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
     *
     */
    @GET
    @Path("/download/Minecraft-JSONs/{versionJsonId}.json")
    @Produces({ "application/json" })
    @ApiOperation(value = "Get archived Minecraft version info", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Archived Minecraft version metadata", response = ArchivedMinecraftVersionInfo.class),
        @ApiResponse(code = 404, message = "Archived version JSON not found") })
    public ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(@PathParam("versionJsonId") String versionJsonId);

    /**
     * Get old Minecraft snapshots manifest
     *
     * Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     *
     */
    @GET
    @Path("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")
    @Produces({ "application/json" })
    @ApiOperation(value = "Get old Minecraft snapshots manifest", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Old Minecraft snapshots manifest", response = OldSnapshotsManifest.class) })
    public OldSnapshotsManifest getOldMinecraftSnapshots();
}
