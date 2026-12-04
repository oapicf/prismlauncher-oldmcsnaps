package com.prokarma.pkmst.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.net.URI;
/**
 * Response class to be returned by Api
 * @author pkmst
 *
 */
/**
 * OldSnapshot
 */

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPKMSTServerCodegen", date = "2026-12-04T13:47:36.171483977Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class OldSnapshot   {
  @JsonProperty("id")
  private String id;

  @JsonProperty("wiki")
  private URI wiki;

  @JsonProperty("url")
  private URI url;

  @JsonProperty("sha1")
  private String sha1;

  @JsonProperty("size")
  private Long size;

  @JsonProperty("jar")
  private URI jar;

  public OldSnapshot id(String id) {
    this.id = id;
    return this;
  }

  /**
   * PrismLauncher's identifier for the Minecraft version.
   * @return id
   */
  @ApiModelProperty(example = "b1_9-pre3", required = true, value = "PrismLauncher's identifier for the Minecraft version.")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public OldSnapshot wiki(URI wiki) {
    this.wiki = wiki;
    return this;
  }

  /**
   * Minecraft Wiki page for the version.
   * @return wiki
   */
  @ApiModelProperty(example = "https://minecraft.wiki/w/Java_Edition_b1.9-pre3", required = true, value = "Minecraft Wiki page for the version.")
  public URI getWiki() {
    return wiki;
  }

  public void setWiki(URI wiki) {
    this.wiki = wiki;
  }

  public OldSnapshot url(URI url) {
    this.url = url;
    return this;
  }

  /**
   * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
   * @return url
   */
  @ApiModelProperty(example = "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json", required = true, value = "URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.")
  public URI getUrl() {
    return url;
  }

  public void setUrl(URI url) {
    this.url = url;
  }

  public OldSnapshot sha1(String sha1) {
    this.sha1 = sha1;
    return this;
  }

  /**
   * SHA-1 digest of the archived client JAR.
   * @return sha1
   */
  @ApiModelProperty(example = "5b7fe76a602b7511c97740e36dc25040ccb6e76b", required = true, value = "SHA-1 digest of the archived client JAR.")
  public String getSha1() {
    return sha1;
  }

  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

  public OldSnapshot size(Long size) {
    this.size = size;
    return this;
  }

  /**
   * Size of the archived client JAR in bytes.
   * minimum: 0
   * @return size
   */
  @ApiModelProperty(example = "2087104", required = true, value = "Size of the archived client JAR in bytes.")
  public Long getSize() {
    return size;
  }

  public void setSize(Long size) {
    this.size = size;
  }

  public OldSnapshot jar(URI jar) {
    this.jar = jar;
    return this;
  }

  /**
   * Direct URL of the archived Minecraft client JAR.
   * @return jar
   */
  @ApiModelProperty(example = "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar", required = true, value = "Direct URL of the archived Minecraft client JAR.")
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
    return Objects.equals(this.id, oldSnapshot.id) &&
        Objects.equals(this.wiki, oldSnapshot.wiki) &&
        Objects.equals(this.url, oldSnapshot.url) &&
        Objects.equals(this.sha1, oldSnapshot.sha1) &&
        Objects.equals(this.size, oldSnapshot.size) &&
        Objects.equals(this.jar, oldSnapshot.jar);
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

