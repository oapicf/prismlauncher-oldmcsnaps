package org.openapitools.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import javax.validation.constraints.*;
import javax.validation.Valid;

import io.swagger.annotations.*;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Reference to the Minecraft asset index used by the version.
 **/
@ApiModel(description = "Reference to the Minecraft asset index used by the version.")
@JsonTypeName("AssetIndex")
@JsonFormat(shape=JsonFormat.Shape.OBJECT)
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-04T13:47:52.633378974Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class AssetIndex extends HashMap<String, Object>  {
  private String id;
  private String sha1;
  private Long size;
  private Long totalSize;
  private URI url;

  public AssetIndex() {
  }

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

  @JsonProperty("id")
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
   @Pattern(regexp="^[0-9a-fA-F]{40}$")public String getSha1() {
    return sha1;
  }

  @JsonProperty("sha1")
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
   @Min(0L)public Long getSize() {
    return size;
  }

  @JsonProperty("size")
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
   @Min(0L)public Long getTotalSize() {
    return totalSize;
  }

  @JsonProperty("totalSize")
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

  @JsonProperty("url")
  public void setUrl(URI url) {
    this.url = url;
  }

  /**
   * Set the additional (undeclared) property with the specified name and value.
   * Creates the property if it does not already exist, otherwise replaces it.
   * @param key the name of the property
   * @param value the value of the property
   * @return self reference
   */
  @JsonAnySetter
  public AssetIndex putAdditionalProperty(String key, Object value) {
    this.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) properties.
   * @return the additional (undeclared) properties
   */
  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return this;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   * @param key the name of the property
   * @return the additional (undeclared) property with the specified name
   */
  public Object getAdditionalProperty(String key) {
    return this.get(key);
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
    return Objects.equals(this.id, assetIndex.id) &&
        Objects.equals(this.sha1, assetIndex.sha1) &&
        Objects.equals(this.size, assetIndex.size) &&
        Objects.equals(this.totalSize, assetIndex.totalSize) &&
        Objects.equals(this.url, assetIndex.url) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, sha1, size, totalSize, url, super.hashCode());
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
