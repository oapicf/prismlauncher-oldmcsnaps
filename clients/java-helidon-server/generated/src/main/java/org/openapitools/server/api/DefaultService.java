package org.openapitools.server.api;

import org.openapitools.server.model.ArchivedMinecraftVersionInfo;
import java.util.HexFormat;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openapitools.server.model.OldSnapshotsManifest;
import io.helidon.http.Status;

import io.helidon.webserver.http.HttpRules;
import io.helidon.webserver.http.ServerRequest;
import io.helidon.webserver.http.ServerResponse;
import io.helidon.webserver.http.HttpService;

@io.helidon.common.Generated(value = "org.openapitools.codegen.languages.JavaHelidonServerCodegen",
                             trigger = "tag = 'Default'",
                             version = "7.26.0")
public interface DefaultService extends HttpService {

    /**
     * A service registers itself by updating the routing rules.
     * @param rules the routing rules.
     */
    @Override
    default void routing(HttpRules rules) {
        rules.get("/download/Minecraft-JSONs/{versionJsonId}.json", this::getArchivedMinecraftVersionInfo);
        rules.get("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json", this::getOldMinecraftSnapshots);
    }


    /**
     * GET /download/Minecraft-JSONs/{versionJsonId}.json : Get archived Minecraft version info.
     *
     * @param request the server request
     * @param response the server response
     */
    void getArchivedMinecraftVersionInfo(ServerRequest request, ServerResponse response);
    /**
     * GET /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json : Get old Minecraft snapshots manifest.
     *
     * @param request the server request
     * @param response the server response
     */
    void getOldMinecraftSnapshots(ServerRequest request, ServerResponse response);
}
