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
package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.net.URI;





@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaUndertowServerCodegen", date = "2026-12-04T13:47:38.954130149Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class OldSnapshot   {
  
  private String id;
  private URI wiki;
  private URI url;
  private String sha1;
  private Long size;
  private URI jar;

  /**
   * PrismLauncher's identifier for the Minecraft version.
   */
  public OldSnapshot id(String id) {
    this.id = id;
    return this;
  }

  
  @ApiModelProperty(example = "b1_9-pre3", required = true, value = "PrismLauncher's identifier for the Minecraft version.")
  @JsonProperty("id")
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }

  /**
   * Minecraft Wiki page for the version.
   */
  public OldSnapshot wiki(URI wiki) {
    this.wiki = wiki;
    return this;
  }

  
  @ApiModelProperty(example = "https://minecraft.wiki/w/Java_Edition_b1.9-pre3", required = true, value = "Minecraft Wiki page for the version.")
  @JsonProperty("wiki")
  public URI getWiki() {
    return wiki;
  }
  public void setWiki(URI wiki) {
    this.wiki = wiki;
  }

  /**
   * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
   */
  public OldSnapshot url(URI url) {
    this.url = url;
    return this;
  }

  
  @ApiModelProperty(example = "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json", required = true, value = "URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.")
  @JsonProperty("url")
  public URI getUrl() {
    return url;
  }
  public void setUrl(URI url) {
    this.url = url;
  }

  /**
   * SHA-1 digest of the archived client JAR.
   */
  public OldSnapshot sha1(String sha1) {
    this.sha1 = sha1;
    return this;
  }

  
  @ApiModelProperty(example = "5b7fe76a602b7511c97740e36dc25040ccb6e76b", required = true, value = "SHA-1 digest of the archived client JAR.")
  @JsonProperty("sha1")
  public String getSha1() {
    return sha1;
  }
  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

  /**
   * Size of the archived client JAR in bytes.
   * minimum: 0
   */
  public OldSnapshot size(Long size) {
    this.size = size;
    return this;
  }

  
  @ApiModelProperty(example = "2087104", required = true, value = "Size of the archived client JAR in bytes.")
  @JsonProperty("size")
  public Long getSize() {
    return size;
  }
  public void setSize(Long size) {
    this.size = size;
  }

  /**
   * Direct URL of the archived Minecraft client JAR.
   */
  public OldSnapshot jar(URI jar) {
    this.jar = jar;
    return this;
  }

  
  @ApiModelProperty(example = "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar", required = true, value = "Direct URL of the archived Minecraft client JAR.")
  @JsonProperty("jar")
  public URI getJar() {
    return jar;
  }
  public void setJar(URI jar) {
    this.jar = jar;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OldSnapshot oldSnapshot = (OldSnapshot) o;
    return Objects.equals(id, oldSnapshot.id) &&
        Objects.equals(wiki, oldSnapshot.wiki) &&
        Objects.equals(url, oldSnapshot.url) &&
        Objects.equals(sha1, oldSnapshot.sha1) &&
        Objects.equals(size, oldSnapshot.size) &&
        Objects.equals(jar, oldSnapshot.jar);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, wiki, url, sha1, size, jar);
  }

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
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

