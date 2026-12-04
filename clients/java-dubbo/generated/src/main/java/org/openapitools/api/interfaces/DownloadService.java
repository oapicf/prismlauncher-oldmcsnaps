package org.openapitools.api.interfaces;

import org.openapitools.model.ArchivedMinecraftVersionInfo;
import org.openapitools.model.*;
import java.util.List;
import java.util.Map;
import java.time.OffsetDateTime;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.annotation.Generated;


@Generated(value = "org.openapitools.codegen.languages.JavaDubboServerCodegen", comments = "Generator version: 7.26.0")

public interface DownloadService {

    /**
     * Get archived Minecraft version info
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
     *
     * @param versionJsonId Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. (required)
     * @return ArchivedMinecraftVersionInfo
     */
    ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(
        String versionJsonId
    );
}
