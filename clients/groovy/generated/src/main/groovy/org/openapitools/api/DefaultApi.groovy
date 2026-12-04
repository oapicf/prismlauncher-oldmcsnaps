package org.openapitools.api;

import org.openapitools.api.ApiUtils
import org.openapitools.model.ArchivedMinecraftVersionInfo
import org.openapitools.model.OldSnapshotsManifest

class DefaultApi {
    String basePath = "https://raw.githubusercontent.com"
    String versionPath = ""
    ApiUtils apiUtils = new ApiUtils();

    def getArchivedMinecraftVersionInfo ( String versionJsonId, Closure onSuccess, Closure onFailure)  {
        String resourcePath = "/download/Minecraft-JSONs/${versionJsonId}.json"

        // params
        def queryParams = [:]
        def headerParams = [:]
        def bodyParams
        def accept
        def contentType

        // verify required params are set
        if (versionJsonId == null) {
            throw new RuntimeException("missing required params versionJsonId")
        }





        accept = apiUtils.selectHeaderAccept(["application/json"])

        apiUtils.invokeApi(onSuccess, onFailure, basePath, versionPath, resourcePath, queryParams, headerParams, bodyParams, accept, contentType,
                    "GET", "",
                    ArchivedMinecraftVersionInfo.class )

    }

    def getOldMinecraftSnapshots ( Closure onSuccess, Closure onFailure)  {
        String resourcePath = "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"

        // params
        def queryParams = [:]
        def headerParams = [:]
        def bodyParams
        def accept
        def contentType






        accept = apiUtils.selectHeaderAccept(["application/json"])

        apiUtils.invokeApi(onSuccess, onFailure, basePath, versionPath, resourcePath, queryParams, headerParams, bodyParams, accept, contentType,
                    "GET", "",
                    OldSnapshotsManifest.class )

    }

}
