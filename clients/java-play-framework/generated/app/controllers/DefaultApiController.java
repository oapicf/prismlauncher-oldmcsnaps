package controllers;

import apimodels.ArchivedMinecraftVersionInfo;
import apimodels.OldSnapshotsManifest;

import com.typesafe.config.Config;
import play.mvc.Controller;
import play.mvc.Result;
import play.mvc.Http;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.google.inject.Inject;
import java.io.File;
import play.libs.Files.TemporaryFile;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;

import javax.validation.constraints.*;
import javax.validation.Valid;
import com.typesafe.config.Config;

import openapitools.OpenAPIUtils.ApiAction;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPlayFrameworkCodegen", date = "2026-12-04T13:47:37.535329474Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class DefaultApiController extends Controller {
    private final DefaultApiControllerImpInterface imp;
    private final ObjectMapper mapper;
    private final Config configuration;

    @Inject
    private DefaultApiController(Config configuration, DefaultApiControllerImpInterface imp) {
        this.imp = imp;
        mapper = new ObjectMapper();
        this.configuration = configuration;
    }

    @ApiAction
    public Result getArchivedMinecraftVersionInfo(Http.Request request, String versionJsonId) throws Exception {
        return imp.getArchivedMinecraftVersionInfoHttp(request, versionJsonId);
    }

    @ApiAction
    public Result getOldMinecraftSnapshots(Http.Request request) throws Exception {
        return imp.getOldMinecraftSnapshotsHttp(request);
    }

}
