package org.openapitools.api.impl;

import org.openapitools.api.*;
import org.openapitools.model.ArchivedMinecraftVersionInfo;
import org.openapitools.model.OldSnapshotsManifest;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import org.apache.cxf.jaxrs.model.wadl.Description;
import org.apache.cxf.jaxrs.model.wadl.DocTarget;

import org.apache.cxf.jaxrs.ext.multipart.*;

import io.swagger.annotations.Api;

/**
 * PrismLauncher Old Minecraft Snapshots
 *
 * <p>SDK-friendly OpenAPI description for PrismLauncher's old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.
 *
 */
public class DefaultApiServiceImpl implements DefaultApi {
    /**
     * Get archived Minecraft version info
     *
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
     *
     */
    @Override
    public ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(String versionJsonId) {
        // TODO: Implement...
        return null;
    }

    /**
     * Get old Minecraft snapshots manifest
     *
     * Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     *
     */
    @Override
    public OldSnapshotsManifest getOldMinecraftSnapshots() {
        // TODO: Implement...
        return null;
    }

}
