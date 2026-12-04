package org.openapitools.api;

import org.openapitools.model.ArchivedMinecraftVersionInfo;
import org.openapitools.model.OldSnapshotsManifest;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import jakarta.inject.Inject;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;

/**
 * API tests for DefaultApi
 */
@MicronautTest
public class DefaultApiTest {

    @Inject
    DefaultApi api;

    
    /**
     * Get archived Minecraft version info
     *
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
     */
    @Test
    @Disabled("Not Implemented")
    public void getArchivedMinecraftVersionInfoTest() {
        // given
        String versionJsonId = "b1.9-pre3";

        // when
        ArchivedMinecraftVersionInfo body = api.getArchivedMinecraftVersionInfo(versionJsonId).block();

        // then
        // TODO implement the getArchivedMinecraftVersionInfoTest()
    }

    
    /**
     * Get old Minecraft snapshots manifest
     *
     * Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     */
    @Test
    @Disabled("Not Implemented")
    public void getOldMinecraftSnapshotsTest() {
        // given

        // when
        OldSnapshotsManifest body = api.getOldMinecraftSnapshots().block();

        // then
        // TODO implement the getOldMinecraftSnapshotsTest()
    }

    
}
