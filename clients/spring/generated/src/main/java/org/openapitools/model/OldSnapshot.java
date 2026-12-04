package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.net.URI;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OldSnapshot
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-04T13:49:29.750648925Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class OldSnapshot {

  private String id;

  private URI wiki;

  private URI url;

  private String sha1;

  private Long size;

  private URI jar;

  public OldSnapshot() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public OldSnapshot(String id, URI wiki, URI url, String sha1, Long size, URI jar) {
    this.id = id;
    this.wiki = wiki;
    this.url = url;
    this.sha1 = sha1;
    this.size = size;
    this.jar = jar;
  }

  public OldSnapshot id(String id) {
    this.id = id;
    return this;
  }

  /**
   * PrismLauncher's identifier for the Minecraft version.
   * @return id
   */
  @NotNull 
  @Schema(name = "id", example = "b1_9-pre3", description = "PrismLauncher's identifier for the Minecraft version.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  @JsonProperty("id")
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
  @NotNull @Valid 
  @Schema(name = "wiki", example = "https://minecraft.wiki/w/Java_Edition_b1.9-pre3", description = "Minecraft Wiki page for the version.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("wiki")
  public URI getWiki() {
    return wiki;
  }

  @JsonProperty("wiki")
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
  @NotNull @Valid 
  @Schema(name = "url", example = "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json", description = "URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("url")
  public URI getUrl() {
    return url;
  }

  @JsonProperty("url")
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
  @NotNull @Pattern(regexp = "^[0-9a-fA-F]{40}$") 
  @Schema(name = "sha1", example = "5b7fe76a602b7511c97740e36dc25040ccb6e76b", description = "SHA-1 digest of the archived client JAR.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sha1")
  public String getSha1() {
    return sha1;
  }

  @JsonProperty("sha1")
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
  @NotNull @Min(value = 0L) 
  @Schema(name = "size", example = "2087104", description = "Size of the archived client JAR in bytes.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("size")
  public Long getSize() {
    return size;
  }

  @JsonProperty("size")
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
  @NotNull @Valid 
  @Schema(name = "jar", example = "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar", description = "Direct URL of the archived Minecraft client JAR.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("jar")
  public URI getJar() {
    return jar;
  }

  @JsonProperty("jar")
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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

