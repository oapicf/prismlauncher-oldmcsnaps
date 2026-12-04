package org.openapitools.model;

import groovy.transform.Canonical
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.net.URI;

@Canonical
class OldSnapshot {
    /* PrismLauncher's identifier for the Minecraft version. */
    String id
    /* Minecraft Wiki page for the version. */
    URI wiki
    /* URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`. */
    URI url
    /* SHA-1 digest of the archived client JAR. */
    String sha1
    /* Size of the archived client JAR in bytes. */
    Long size
    /* Direct URL of the archived Minecraft client JAR. */
    URI jar
}
