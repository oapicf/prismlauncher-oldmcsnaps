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
import java.util.HashMap;
import java.util.Map;



/**
 * Reference to the Minecraft asset index used by the version.
 */

@ApiModel(description = "Reference to the Minecraft asset index used by the version.")
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaUndertowServerCodegen", date = "2026-12-04T13:47:38.954130149Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class AssetIndex extends HashMap<String, Object>  {
  
  private String id;
  private String sha1;
  private Long size;
  private Long totalSize;
  private URI url;

  /**
   */
  public AssetIndex id(String id) {
    this.id = id;
    return this;
  }

  
  @ApiModelProperty(example = "pre-1.6", value = "")
  @JsonProperty("id")
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }

  /**
   */
  public AssetIndex sha1(String sha1) {
    this.sha1 = sha1;
    return this;
  }

  
  @ApiModelProperty(example = "4759bad2824e419da9db32861fcdc3a274336532", value = "")
  @JsonProperty("sha1")
  public String getSha1() {
    return sha1;
  }
  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

  /**
   * minimum: 0
   */
  public AssetIndex size(Long size) {
    this.size = size;
    return this;
  }

  
  @ApiModelProperty(example = "73813", value = "")
  @JsonProperty("size")
  public Long getSize() {
    return size;
  }
  public void setSize(Long size) {
    this.size = size;
  }

  /**
   * minimum: 0
   */
  public AssetIndex totalSize(Long totalSize) {
    this.totalSize = totalSize;
    return this;
  }

  
  @ApiModelProperty(example = "49381897", value = "")
  @JsonProperty("totalSize")
  public Long getTotalSize() {
    return totalSize;
  }
  public void setTotalSize(Long totalSize) {
    this.totalSize = totalSize;
  }

  /**
   */
  public AssetIndex url(URI url) {
    this.url = url;
    return this;
  }

  
  @ApiModelProperty(example = "https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json", value = "")
  @JsonProperty("url")
  public URI getUrl() {
    return url;
  }
  public void setUrl(URI url) {
    this.url = url;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AssetIndex assetIndex = (AssetIndex) o;
    return Objects.equals(id, assetIndex.id) &&
        Objects.equals(sha1, assetIndex.sha1) &&
        Objects.equals(size, assetIndex.size) &&
        Objects.equals(totalSize, assetIndex.totalSize) &&
        Objects.equals(url, assetIndex.url);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, sha1, size, totalSize, url);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AssetIndex {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    sha1: ").append(toIndentedString(sha1)).append("\n");
    sb.append("    size: ").append(toIndentedString(size)).append("\n");
    sb.append("    totalSize: ").append(toIndentedString(totalSize)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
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

