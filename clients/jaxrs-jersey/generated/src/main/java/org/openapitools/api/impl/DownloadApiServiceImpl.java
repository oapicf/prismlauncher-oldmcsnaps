package org.openapitools.api.impl;

import org.openapitools.api.*;
import org.openapitools.model.ArchivedMinecraftVersionInfo;

import java.util.List;
import org.openapitools.api.NotFoundException;

import java.io.InputStream;

import org.glassfish.jersey.media.multipart.FormDataBodyPart;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.validation.constraints.*;
import javax.validation.Valid;
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJerseyServerCodegen", date = "2026-12-04T13:47:47.080317153Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class DownloadApiServiceImpl extends DownloadApiService {
    @Override
    public Response getArchivedMinecraftVersionInfo(String versionJsonId, SecurityContext securityContext) throws NotFoundException {
        // do some magic!
        return Response.ok().entity(new ApiResponseMessage(ApiResponseMessage.OK, "magic!")).build();
    }
}
