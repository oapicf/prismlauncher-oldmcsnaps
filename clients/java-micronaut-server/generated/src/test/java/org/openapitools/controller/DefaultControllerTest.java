package org.openapitools.controller;

import org.openapitools.model.ArchivedMinecraftVersionInfo;
import org.openapitools.model.OldSnapshotsManifest;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.runtime.server.EmbeddedServer;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MutableHttpRequest;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.uri.UriTemplate;
import io.micronaut.http.cookie.Cookie;
import io.micronaut.http.client.multipart.MultipartBody;
import io.micronaut.core.type.Argument;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Assertions;
import jakarta.inject.Inject;
import reactor.core.publisher.Mono;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;


/**
 * API tests for DefaultController
 */
@MicronautTest
public class DefaultControllerTest {

    @Inject
    EmbeddedServer server;

    @Inject
    @Client
    HttpClient client;

    @Inject
    DefaultController controller;

    /**
     * This test is used to validate the implementation of getArchivedMinecraftVersionInfo() method
     *
     * The method should: Get archived Minecraft version info
     *
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
     *
     * TODO fill in the parameters and test return value.
     */
    @Test
    @Disabled("Not Implemented")
    void getArchivedMinecraftVersionInfoMethodTest() {
        // given
        String versionJsonId = "b1.9-pre3";

        // when
        ArchivedMinecraftVersionInfo result = controller.getArchivedMinecraftVersionInfo(versionJsonId).block();

        // then
        Assertions.assertTrue(true);
    }

    /**
     * This test is used to check that the api available to client through
     * '/download/Minecraft-JSONs/{versionJsonId}.json' to the features of getArchivedMinecraftVersionInfo() works as desired.
     *
     * TODO fill in the request parameters and test response.
     */
    @Test
    @Disabled("Not Implemented")
    void getArchivedMinecraftVersionInfoClientApiTest() throws IOException {
        // given
        String uri = UriTemplate.of("/download/Minecraft-JSONs/{versionJsonId}.json").expand(new HashMap<String, Object>(){{
            // Fill in the path variables
            put("versionJsonId", "b1.9-pre3");
        }});
        MutableHttpRequest<?> request = HttpRequest.GET(uri)
            .accept("[Ljava.lang.String;@3531f3ca");

        // when
        HttpResponse<?> response = client.toBlocking().exchange(request, ArchivedMinecraftVersionInfo.class);

        // then
        Assertions.assertEquals(HttpStatus.OK, response.status());
    }

    /**
     * This test is used to validate the implementation of getOldMinecraftSnapshots() method
     *
     * The method should: Get old Minecraft snapshots manifest
     *
     * Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     *
     * TODO fill in the parameters and test return value.
     */
    @Test
    @Disabled("Not Implemented")
    void getOldMinecraftSnapshotsMethodTest() {
        // given

        // when
        OldSnapshotsManifest result = controller.getOldMinecraftSnapshots().block();

        // then
        Assertions.assertTrue(true);
    }

    /**
     * This test is used to check that the api available to client through
     * '/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json' to the features of getOldMinecraftSnapshots() works as desired.
     *
     * TODO fill in the request parameters and test response.
     */
    @Test
    @Disabled("Not Implemented")
    void getOldMinecraftSnapshotsClientApiTest() throws IOException {
        // given
        String uri = UriTemplate.of("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json").expand(new HashMap<>());
        MutableHttpRequest<?> request = HttpRequest.GET(uri)
            .accept("[Ljava.lang.String;@7fcf294e");

        // when
        HttpResponse<?> response = client.toBlocking().exchange(request, OldSnapshotsManifest.class);

        // then
        Assertions.assertEquals(HttpStatus.OK, response.status());
    }

}
