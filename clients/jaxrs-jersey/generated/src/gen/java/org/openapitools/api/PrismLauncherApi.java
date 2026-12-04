package org.openapitools.api;

import org.openapitools.api.PrismLauncherApiService;
import org.openapitools.api.factories.PrismLauncherApiServiceFactory;

import io.swagger.annotations.ApiParam;
import io.swagger.jaxrs.*;

import org.openapitools.model.OldSnapshotsManifest;

import java.util.Map;
import java.util.List;
import org.openapitools.api.NotFoundException;

import java.io.InputStream;

import org.glassfish.jersey.media.multipart.FormDataParam;
import org.glassfish.jersey.media.multipart.FormDataBodyPart;

import javax.servlet.ServletConfig;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.*;
import javax.validation.constraints.*;
import javax.validation.Valid;

@Path("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")


@io.swagger.annotations.Api(description = "the PrismLauncher API")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJerseyServerCodegen", date = "2026-12-04T13:47:47.080317153Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class PrismLauncherApi  {
   private final PrismLauncherApiService delegate;

   public PrismLauncherApi(@Context ServletConfig servletContext) {
      PrismLauncherApiService delegate = null;

      if (servletContext != null) {
         String implClass = servletContext.getInitParameter("PrismLauncherApi.implementation");
         if (implClass != null && !"".equals(implClass.trim())) {
            try {
               delegate = (PrismLauncherApiService) Class.forName(implClass).getDeclaredConstructor().newInstance();
            } catch (Exception e) {
               throw new RuntimeException(e);
            }
         }
      }

      if (delegate == null) {
         delegate = PrismLauncherApiServiceFactory.getPrismLauncherApi();
      }

      this.delegate = delegate;
   }

    @javax.ws.rs.GET
    
    
    @Produces({ "application/json" })
    @io.swagger.annotations.ApiOperation(value = "Get old Minecraft snapshots manifest", notes = "Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.", response = OldSnapshotsManifest.class, tags={  })
    @io.swagger.annotations.ApiResponses(value = {
        @io.swagger.annotations.ApiResponse(code = 200, message = "Old Minecraft snapshots manifest", response = OldSnapshotsManifest.class)
    })
    public Response getOldMinecraftSnapshots(@Context SecurityContext securityContext)
    throws NotFoundException {
        return delegate.getOldMinecraftSnapshots(securityContext);
    }
}
