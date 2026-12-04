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

import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
/**
 * Reference to the Minecraft asset index used by the version.
 */

@Schema(name = "AssetIndex", description = "Reference to the Minecraft asset index used by the version.")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-04T13:49:29.750648925Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class AssetIndex {

  private @Nullable String id;

  private @Nullable String sha1;

  private @Nullable Long size;

  private @Nullable Long totalSize;

  private @Nullable URI url;

  public AssetIndex id(@Nullable String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", example = "pre-1.6", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public @Nullable String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(@Nullable String id) {
    this.id = id;
  }

  public AssetIndex sha1(@Nullable String sha1) {
    this.sha1 = sha1;
    return this;
  }

  /**
   * Get sha1
   * @return sha1
   */
  @Pattern(regexp = "^[0-9a-fA-F]{40}$") 
  @Schema(name = "sha1", example = "4759bad2824e419da9db32861fcdc3a274336532", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sha1")
  public @Nullable String getSha1() {
    return sha1;
  }

  @JsonProperty("sha1")
  public void setSha1(@Nullable String sha1) {
    this.sha1 = sha1;
  }

  public AssetIndex size(@Nullable Long size) {
    this.size = size;
    return this;
  }

  /**
   * Get size
   * minimum: 0
   * @return size
   */
  @Min(value = 0L) 
  @Schema(name = "size", example = "73813", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("size")
  public @Nullable Long getSize() {
    return size;
  }

  @JsonProperty("size")
  public void setSize(@Nullable Long size) {
    this.size = size;
  }

  public AssetIndex totalSize(@Nullable Long totalSize) {
    this.totalSize = totalSize;
    return this;
  }

  /**
   * Get totalSize
   * minimum: 0
   * @return totalSize
   */
  @Min(value = 0L) 
  @Schema(name = "totalSize", example = "49381897", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalSize")
  public @Nullable Long getTotalSize() {
    return totalSize;
  }

  @JsonProperty("totalSize")
  public void setTotalSize(@Nullable Long totalSize) {
    this.totalSize = totalSize;
  }

  public AssetIndex url(@Nullable URI url) {
    this.url = url;
    return this;
  }

  /**
   * Get url
   * @return url
   */
  @Valid 
  @Schema(name = "url", example = "https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("url")
  public @Nullable URI getUrl() {
    return url;
  }

  @JsonProperty("url")
  public void setUrl(@Nullable URI url) {
    this.url = url;
  }
    /**
    * A container for additional, undeclared properties.
    * This is a holder for any undeclared properties as specified with
    * the 'additionalProperties' keyword in the OAS document.
    */
    private Map<String, Object> additionalProperties;

    /**
    * Set the additional (undeclared) property with the specified name and value.
    * If the property does not already exist, create it otherwise replace it.
    */
    @JsonAnySetter
    public AssetIndex putAdditionalProperty(String key, Object value) {
        if (this.additionalProperties == null) {
            this.additionalProperties = new HashMap<String, Object>();
        }
        this.additionalProperties.put(key, value);
        return this;
    }

    /**
    * Return the additional (undeclared) property.
    */
    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }

    /**
    * Return the additional (undeclared) property with the specified name.
    */
    public Object getAdditionalProperty(String key) {
        if (this.additionalProperties == null) {
            return null;
        }
        return this.additionalProperties.get(key);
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
    Objects.equals(this.additionalProperties, assetIndex.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, sha1, size, totalSize, url, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AssetIndex {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    sha1: ").append(toIndentedString(sha1)).append("\n");
    sb.append("    size: ").append(toIndentedString(size)).append("\n");
    sb.append("    totalSize: ").append(toIndentedString(totalSize)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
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

