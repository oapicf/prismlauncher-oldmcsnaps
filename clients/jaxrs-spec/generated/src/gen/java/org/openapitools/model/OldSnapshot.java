package org.openapitools.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.net.URI;
import javax.validation.constraints.*;
import javax.validation.Valid;

import io.swagger.annotations.*;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;
import org.openapitools.jackson.nullable.JsonNullable;



@JsonTypeName("OldSnapshot")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-04T13:47:52.633378974Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class OldSnapshot   {
  private String id;
  private URI wiki;
  private URI url;
  private String sha1;
  private Long size;
  private URI jar;

  public OldSnapshot() {
  }

  @JsonCreator
  public OldSnapshot(
    @JsonProperty(required = true, value = "id") String id,
    @JsonProperty(required = true, value = "wiki") URI wiki,
    @JsonProperty(required = true, value = "url") URI url,
    @JsonProperty(required = true, value = "sha1") String sha1,
    @JsonProperty(required = true, value = "size") Long size,
    @JsonProperty(required = true, value = "jar") URI jar
  ) {
    this.id = id;
    this.wiki = wiki;
    this.url = url;
    this.sha1 = sha1;
    this.size = size;
    this.jar = jar;
  }

  /**
   * PrismLauncher&#39;s identifier for the Minecraft version.
   **/
  public OldSnapshot id(String id) {
    this.id = id;
    return this;
  }

  
  @ApiModelProperty(example = "b1_9-pre3", required = true, value = "PrismLauncher's identifier for the Minecraft version.")
  @JsonProperty(required = true, value = "id")
  @NotNull public String getId() {
    return id;
  }

  @JsonProperty(required = true, value = "id")
  public void setId(String id) {
    this.id = id;
  }

  /**
   * Minecraft Wiki page for the version.
   **/
  public OldSnapshot wiki(URI wiki) {
    this.wiki = wiki;
    return this;
  }

  
  @ApiModelProperty(example = "https://minecraft.wiki/w/Java_Edition_b1.9-pre3", required = true, value = "Minecraft Wiki page for the version.")
  @JsonProperty(required = true, value = "wiki")
  @NotNull public URI getWiki() {
    return wiki;
  }

  @JsonProperty(required = true, value = "wiki")
  public void setWiki(URI wiki) {
    this.wiki = wiki;
  }

  /**
   * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.
   **/
  public OldSnapshot url(URI url) {
    this.url = url;
    return this;
  }

  
  @ApiModelProperty(example = "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json", required = true, value = "URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.")
  @JsonProperty(required = true, value = "url")
  @NotNull public URI getUrl() {
    return url;
  }

  @JsonProperty(required = true, value = "url")
  public void setUrl(URI url) {
    this.url = url;
  }

  /**
   * SHA-1 digest of the archived client JAR.
   **/
  public OldSnapshot sha1(String sha1) {
    this.sha1 = sha1;
    return this;
  }

  
  @ApiModelProperty(example = "5b7fe76a602b7511c97740e36dc25040ccb6e76b", required = true, value = "SHA-1 digest of the archived client JAR.")
  @JsonProperty(required = true, value = "sha1")
  @NotNull  @Pattern(regexp="^[0-9a-fA-F]{40}$")public String getSha1() {
    return sha1;
  }

  @JsonProperty(required = true, value = "sha1")
  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

  /**
   * Size of the archived client JAR in bytes.
   * minimum: 0
   **/
  public OldSnapshot size(Long size) {
    this.size = size;
    return this;
  }

  
  @ApiModelProperty(example = "2087104", required = true, value = "Size of the archived client JAR in bytes.")
  @JsonProperty(required = true, value = "size")
  @NotNull  @Min(0L)public Long getSize() {
    return size;
  }

  @JsonProperty(required = true, value = "size")
  public void setSize(Long size) {
    this.size = size;
  }

  /**
   * Direct URL of the archived Minecraft client JAR.
   **/
  public OldSnapshot jar(URI jar) {
    this.jar = jar;
    return this;
  }

  
  @ApiModelProperty(example = "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar", required = true, value = "Direct URL of the archived Minecraft client JAR.")
  @JsonProperty(required = true, value = "jar")
  @NotNull public URI getJar() {
    return jar;
  }

  @JsonProperty(required = true, value = "jar")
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
