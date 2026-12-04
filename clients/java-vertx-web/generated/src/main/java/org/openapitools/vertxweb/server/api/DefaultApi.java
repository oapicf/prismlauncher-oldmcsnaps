package org.openapitools.vertxweb.server.api;

import org.openapitools.vertxweb.server.model.ArchivedMinecraftVersionInfo;
import org.openapitools.vertxweb.server.model.OldSnapshotsManifest;

import org.openapitools.vertxweb.server.ApiResponse;

import io.vertx.core.Future;
import io.vertx.core.json.JsonObject;

import java.util.List;
import java.util.Map;

public interface DefaultApi  {
    Future<ApiResponse<ArchivedMinecraftVersionInfo>> getArchivedMinecraftVersionInfo(String versionJsonId);
    Future<ApiResponse<OldSnapshotsManifest>> getOldMinecraftSnapshots();
}
