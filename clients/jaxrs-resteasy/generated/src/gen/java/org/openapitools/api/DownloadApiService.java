package org.openapitools.api;

import org.openapitools.api.*;
import org.openapitools.model.*;



import org.openapitools.model.ArchivedMinecraftVersionInfo;

import java.util.List;
import org.openapitools.api.NotFoundException;

import java.io.InputStream;

import javax.validation.constraints.*;
import javax.validation.Valid;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaResteasyServerCodegen", date = "2026-12-04T13:47:49.931211968Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public interface DownloadApiService {
      Response getArchivedMinecraftVersionInfo(String versionJsonId,SecurityContext securityContext)
      throws NotFoundException;


}
