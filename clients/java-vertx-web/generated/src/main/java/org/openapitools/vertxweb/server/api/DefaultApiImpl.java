package org.openapitools.vertxweb.server.api;

import org.openapitools.vertxweb.server.model.ArchivedMinecraftVersionInfo;
import org.openapitools.vertxweb.server.model.OldSnapshotsManifest;

import org.openapitools.vertxweb.server.ApiResponse;

import io.vertx.core.Future;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.handler.HttpException;

import java.util.List;
import java.util.Map;

// Implement this class

public class DefaultApiImpl implements DefaultApi {
    public Future<ApiResponse<ArchivedMinecraftVersionInfo>> getArchivedMinecraftVersionInfo(String versionJsonId) {
        return Future.failedFuture(new HttpException(501));
    }

    public Future<ApiResponse<OldSnapshotsManifest>> getOldMinecraftSnapshots() {
        return Future.failedFuture(new HttpException(501));
    }

}
