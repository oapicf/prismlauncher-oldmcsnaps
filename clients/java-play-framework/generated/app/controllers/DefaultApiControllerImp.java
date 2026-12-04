package controllers;

import apimodels.ArchivedMinecraftVersionInfo;
import apimodels.OldSnapshotsManifest;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.io.FileInputStream;
import play.libs.Files.TemporaryFile;
import javax.validation.constraints.*;
import javax.validation.Valid;
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPlayFrameworkCodegen", date = "2026-12-04T13:47:37.535329474Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class DefaultApiControllerImp extends DefaultApiControllerImpInterface {
    @Override
    public ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(Http.Request request, String versionJsonId) throws Exception {
        //Do your magic!!!
        return new ArchivedMinecraftVersionInfo();
    }

    @Override
    public OldSnapshotsManifest getOldMinecraftSnapshots(Http.Request request) throws Exception {
        //Do your magic!!!
        return new OldSnapshotsManifest();
    }

}
