package org.openapitools.api;

import org.openapitools.api.*;

import org.glassfish.jersey.media.multipart.FormDataBodyPart;

import org.openapitools.model.ArchivedMinecraftVersionInfo;

import java.util.List;
import org.openapitools.api.NotFoundException;

import java.io.InputStream;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.validation.constraints.*;
import javax.validation.Valid;
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJerseyServerCodegen", date = "2026-12-04T13:47:47.080317153Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public abstract class DownloadApiService {
    public abstract Response getArchivedMinecraftVersionInfo(String versionJsonId,SecurityContext securityContext) throws NotFoundException;
}
