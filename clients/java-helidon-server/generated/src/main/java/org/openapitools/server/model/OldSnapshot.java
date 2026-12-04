package org.openapitools.server.model;

import java.net.URI;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;



public class OldSnapshot   {

    private String id;
    private URI wiki;
    private URI url;
    private String sha1;
    private Long size;
    private URI jar;

    /**
     * Default constructor.
     */
    public OldSnapshot() {
    // JSON-B / Jackson
    }

    /**
     * Create OldSnapshot.
     *
     * @param id PrismLauncher&#39;s identifier for the Minecraft version.
     * @param wiki Minecraft Wiki page for the version.
     * @param url URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.
     * @param sha1 SHA-1 digest of the archived client JAR.
     * @param size Size of the archived client JAR in bytes.
     * @param jar Direct URL of the archived Minecraft client JAR.
     */
    public OldSnapshot(
        String id, 
        URI wiki, 
        URI url, 
        String sha1, 
        Long size, 
        URI jar
    ) {
        this.id = id;
        this.wiki = wiki;
        this.url = url;
        this.sha1 = sha1;
        this.size = size;
        this.jar = jar;
    }



    /**
     * PrismLauncher's identifier for the Minecraft version.
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    /**
     * Minecraft Wiki page for the version.
     * @return wiki
     */
    public URI getWiki() {
        return wiki;
    }

    public void setWiki(URI wiki) {
        this.wiki = wiki;
    }

    /**
     * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
     * @return url
     */
    public URI getUrl() {
        return url;
    }

    public void setUrl(URI url) {
        this.url = url;
    }

    /**
     * SHA-1 digest of the archived client JAR.
     * @return sha1
     */
    public String getSha1() {
        return sha1;
    }

    public void setSha1(String sha1) {
        this.sha1 = sha1;
    }

    /**
     * Size of the archived client JAR in bytes.
     * minimum: 0
     * @return size
     */
    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    /**
     * Direct URL of the archived Minecraft client JAR.
     * @return jar
     */
    public URI getJar() {
        return jar;
    }

    public void setJar(URI jar) {
        this.jar = jar;
    }

    /**
      * Create a string representation of this pojo.
    **/
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OldSnapshot {\n");
        
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    wiki: ").append(toIndentedString(wiki)).append("\n");
        sb.append("    url: ").append(toIndentedString(url)).append("\n");
        sb.append("    sha1: ").append(toIndentedString(sha1)).append("\n");
        sb.append("    size: ").append(toIndentedString(size)).append("\n");
        sb.append("    jar: ").append(toIndentedString(jar)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
    */
    private static String toIndentedString(Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}

