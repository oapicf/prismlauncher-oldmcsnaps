package org.openapitools.model;

import java.net.URI;
import javax.validation.constraints.*;
import javax.validation.Valid;

import io.swagger.annotations.ApiModelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;


public class OldSnapshot  {
  
 /**
  * PrismLauncher's identifier for the Minecraft version.
  */
  @ApiModelProperty(example = "b1_9-pre3", required = true, value = "PrismLauncher's identifier for the Minecraft version.")
  private String id;

 /**
  * Minecraft Wiki page for the version.
  */
  @ApiModelProperty(example = "https://minecraft.wiki/w/Java_Edition_b1.9-pre3", required = true, value = "Minecraft Wiki page for the version.")
  private URI wiki;

 /**
  * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
  */
  @ApiModelProperty(example = "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json", required = true, value = "URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.")
  private URI url;

 /**
  * SHA-1 digest of the archived client JAR.
  */
  @ApiModelProperty(example = "5b7fe76a602b7511c97740e36dc25040ccb6e76b", required = true, value = "SHA-1 digest of the archived client JAR.")
  private String sha1;

 /**
  * Size of the archived client JAR in bytes.
  */
  @ApiModelProperty(example = "2087104", required = true, value = "Size of the archived client JAR in bytes.")
  private Long size;

 /**
  * Direct URL of the archived Minecraft client JAR.
  */
  @ApiModelProperty(example = "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar", required = true, value = "Direct URL of the archived Minecraft client JAR.")
  private URI jar;
 /**
  * PrismLauncher&#39;s identifier for the Minecraft version.
  * @return id
  */
  @JsonProperty("id")
  @NotNull
  public String getId() {
    return id;
  }

  /**
   * Sets the <code>id</code> property.
   */
 public void setId(String id) {
    this.id = id;
  }

  /**
   * Sets the <code>id</code> property.
   */
  public OldSnapshot id(String id) {
    this.id = id;
    return this;
  }

 /**
  * Minecraft Wiki page for the version.
  * @return wiki
  */
  @JsonProperty("wiki")
  @NotNull
  public URI getWiki() {
    return wiki;
  }

  /**
   * Sets the <code>wiki</code> property.
   */
 public void setWiki(URI wiki) {
    this.wiki = wiki;
  }

  /**
   * Sets the <code>wiki</code> property.
   */
  public OldSnapshot wiki(URI wiki) {
    this.wiki = wiki;
    return this;
  }

 /**
  * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.
  * @return url
  */
  @JsonProperty("url")
  @NotNull
  public URI getUrl() {
    return url;
  }

  /**
   * Sets the <code>url</code> property.
   */
 public void setUrl(URI url) {
    this.url = url;
  }

  /**
   * Sets the <code>url</code> property.
   */
  public OldSnapshot url(URI url) {
    this.url = url;
    return this;
  }

 /**
  * SHA-1 digest of the archived client JAR.
  * @return sha1
  */
  @JsonProperty("sha1")
  @NotNull
 @Pattern(regexp="^[0-9a-fA-F]{40}$")  public String getSha1() {
    return sha1;
  }

  /**
   * Sets the <code>sha1</code> property.
   */
 public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

  /**
   * Sets the <code>sha1</code> property.
   */
  public OldSnapshot sha1(String sha1) {
    this.sha1 = sha1;
    return this;
  }

 /**
  * Size of the archived client JAR in bytes.
  * minimum: 0
  * @return size
  */
  @JsonProperty("size")
  @NotNull
 @Min(0L)  public Long getSize() {
    return size;
  }

  /**
   * Sets the <code>size</code> property.
   */
 public void setSize(Long size) {
    this.size = size;
  }

  /**
   * Sets the <code>size</code> property.
   */
  public OldSnapshot size(Long size) {
    this.size = size;
    return this;
  }

 /**
  * Direct URL of the archived Minecraft client JAR.
  * @return jar
  */
  @JsonProperty("jar")
  @NotNull
  public URI getJar() {
    return jar;
  }

  /**
   * Sets the <code>jar</code> property.
   */
 public void setJar(URI jar) {
    this.jar = jar;
  }

  /**
   * Sets the <code>jar</code> property.
   */
  public OldSnapshot jar(URI jar) {
    this.jar = jar;
    return this;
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
  private static String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

