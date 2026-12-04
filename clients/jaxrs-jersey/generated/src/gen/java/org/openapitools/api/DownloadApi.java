package org.openapitools.api;

import org.openapitools.api.DownloadApiService;
import org.openapitools.api.factories.DownloadApiServiceFactory;

import io.swagger.annotations.ApiParam;
import io.swagger.jaxrs.*;

import org.openapitools.model.ArchivedMinecraftVersionInfo;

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

@Path("/download/Minecraft-JSONs/{versionJsonId}.json")


@io.swagger.annotations.Api(description = "the download API")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJerseyServerCodegen", date = "2026-12-04T13:47:47.080317153Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class DownloadApi  {
   private final DownloadApiService delegate;

   public DownloadApi(@Context ServletConfig servletContext) {
      DownloadApiService delegate = null;

      if (servletContext != null) {
         String implClass = servletContext.getInitParameter("DownloadApi.implementation");
         if (implClass != null && !"".equals(implClass.trim())) {
            try {
               delegate = (DownloadApiService) Class.forName(implClass).getDeclaredConstructor().newInstance();
            } catch (Exception e) {
               throw new RuntimeException(e);
            }
         }
      }

      if (delegate == null) {
         delegate = DownloadApiServiceFactory.getDownloadApi();
      }

      this.delegate = delegate;
   }

    @javax.ws.rs.GET
    
    
    @Produces({ "application/json" })
    @io.swagger.annotations.ApiOperation(value = "Get archived Minecraft version info", notes = "Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.", response = ArchivedMinecraftVersionInfo.class, tags={  })
    @io.swagger.annotations.ApiResponses(value = {
        @io.swagger.annotations.ApiResponse(code = 200, message = "Archived Minecraft version metadata", response = ArchivedMinecraftVersionInfo.class),
        @io.swagger.annotations.ApiResponse(code = 404, message = "Archived version JSON not found", response = Void.class)
    })
    public Response getArchivedMinecraftVersionInfo(@ApiParam(value = "Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.", required = true) @PathParam("versionJsonId") @NotNull  String versionJsonId,@Context SecurityContext securityContext)
    throws NotFoundException {
        return delegate.getArchivedMinecraftVersionInfo(versionJsonId, securityContext);
    }
}
