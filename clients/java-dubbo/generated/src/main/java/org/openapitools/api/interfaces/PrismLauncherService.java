package org.openapitools.api.interfaces;

import org.openapitools.model.OldSnapshotsManifest;
import org.openapitools.model.*;
import java.util.List;
import java.util.Map;
import java.time.OffsetDateTime;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.annotation.Generated;


@Generated(value = "org.openapitools.codegen.languages.JavaDubboServerCodegen", comments = "Generator version: 7.26.0")

public interface PrismLauncherService {

    /**
     * Get old Minecraft snapshots manifest
     * Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     *
     * @return OldSnapshotsManifest
     */
    OldSnapshotsManifest getOldMinecraftSnapshots(
    );
}
