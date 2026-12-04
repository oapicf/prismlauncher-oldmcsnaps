/*
 * PrismLauncher Old Minecraft Snapshots
 *
 * SDK-friendly OpenAPI description for PrismLauncher's old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.
 *
 * OpenAPI document version: 0.1.0
 * Maintained by: blah+oapicf@cliffano.com
 *
 * AUTO-GENERATED FILE, DO NOT MODIFY!
 */
package org.openapitools.handler;

import io.undertow.server.*;
import io.undertow.util.*;

import org.openapitools.model.*;

@SuppressWarnings("TooManyFunctions")
public interface PathHandlerInterface {

    /**
     * <p>Get archived Minecraft version info</p>
     *
     * <p>Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.</p>
     *
     * <p><b>Endpoint</b>: {@link Methods#GET GET} "/download/Minecraft-JSONs/{versionJsonId}.json" (<i>privileged: false</i>)</p>
     *
     * <p><b>Request parameters</b>:</p>
     * <ul>
     * <li>
     * <p>"<b>versionJsonId</b>"
     * <p>Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.</p>
     * <p>
     * - Parameter type: <b>{@link String}</b><br/>
     * - Appears in: <b>{@link HttpServerExchange#getPathParameters Path}</b><br/>
     * - Required: <b>true</b>
     * </p>
     * </li>
     * </ul>
     *
     * <p><b>Produces</b>: [{isJson=true, mediaType=application/json}]</p>
     * <p><b>Returns</b>: {@link ArchivedMinecraftVersionInfo}</p>
     *
     * <p><b>Responses</b>:</p>
     * <ul>
     * <li><b>200 (success)</b>: Archived Minecraft version metadata</li>
     * <li><b>404 (client error)</b>: Archived version JSON not found</li>
     * </ul>
     */
    @javax.annotation.Nonnull
    HttpHandler getArchivedMinecraftVersionInfo();

    /**
     * <p>Get old Minecraft snapshots manifest</p>
     *
     * <p>Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.</p>
     *
     * <p><b>Endpoint</b>: {@link Methods#GET GET} "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json" (<i>privileged: false</i>)</p>
     *
     * <p><b>Produces</b>: [{isJson=true, mediaType=application/json}]</p>
     * <p><b>Returns</b>: {@link OldSnapshotsManifest}</p>
     *
     * <p><b>Responses</b>:</p>
     * <ul>
     * <li><b>200 (success)</b>: Old Minecraft snapshots manifest</li>
     * </ul>
     */
    @javax.annotation.Nonnull
    HttpHandler getOldMinecraftSnapshots();
}
