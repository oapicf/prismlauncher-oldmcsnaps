package org.openapitools.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import javax.validation.constraints.*;
import javax.validation.Valid;

/**
 * Reference to the Minecraft asset index used by the version.
 **/

import io.swagger.annotations.*;
import java.util.Objects;


@ApiModel(description = "Reference to the Minecraft asset index used by the version.")
public class AssetIndex extends HashMap<String, Object>  {
  
  private String id;

  private String sha1;

  private Long size;

  private Long totalSize;

  private URI url;

  /**
   **/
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
   **/
  public AssetIndex sha1(String sha1) {
    this.sha1 = sha1;
    return this;
  }

  
  @ApiModelProperty(example = "4759bad2824e419da9db32861fcdc3a274336532", value = "")
  @JsonProperty("sha1")
 @Pattern(regexp="^[0-9a-fA-F]{40}$")  public String getSha1() {
    return sha1;
  }
  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }


  /**
   * minimum: 0
   **/
  public AssetIndex size(Long size) {
    this.size = size;
    return this;
  }

  
  @ApiModelProperty(example = "73813", value = "")
  @JsonProperty("size")
 @Min(0L)  public Long getSize() {
    return size;
  }
  public void setSize(Long size) {
    this.size = size;
  }


  /**
   * minimum: 0
   **/
  public AssetIndex totalSize(Long totalSize) {
    this.totalSize = totalSize;
    return this;
  }

  
  @ApiModelProperty(example = "49381897", value = "")
  @JsonProperty("totalSize")
 @Min(0L)  public Long getTotalSize() {
    return totalSize;
  }
  public void setTotalSize(Long totalSize) {
    this.totalSize = totalSize;
  }


  /**
   **/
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
    return super.equals(o) && Objects.equals(this.id, assetIndex.id) &&
        Objects.equals(this.sha1, assetIndex.sha1) &&
        Objects.equals(this.size, assetIndex.size) &&
        Objects.equals(this.totalSize, assetIndex.totalSize) &&
        Objects.equals(this.url, assetIndex.url);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), id, super.hashCode(), sha1, super.hashCode(), size, super.hashCode(), totalSize, super.hashCode(), url);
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

