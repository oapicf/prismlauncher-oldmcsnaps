package org.openapitools.vertxweb.server.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

/**
 * Reference to the Minecraft asset index used by the version.
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetIndex extends HashMap<String, Object>  {
  
  private String id;
  private String sha1;
  private Long size;
  private Long totalSize;
  private URI url;

  public AssetIndex () {

  }

  public AssetIndex (String id, String sha1, Long size, Long totalSize, URI url) {
    this.id = id;
    this.sha1 = sha1;
    this.size = size;
    this.totalSize = totalSize;
    this.url = url;
  }

    
  @JsonProperty("id")
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }

    
  @JsonProperty("sha1")
  public String getSha1() {
    return sha1;
  }
  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

    
  @JsonProperty("size")
  public Long getSize() {
    return size;
  }
  public void setSize(Long size) {
    this.size = size;
  }

    
  @JsonProperty("totalSize")
  public Long getTotalSize() {
    return totalSize;
  }
  public void setTotalSize(Long totalSize) {
    this.totalSize = totalSize;
  }

    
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
    return super.equals(o) && Objects.equals(id, assetIndex.id) &&
        Objects.equals(sha1, assetIndex.sha1) &&
        Objects.equals(size, assetIndex.size) &&
        Objects.equals(totalSize, assetIndex.totalSize) &&
        Objects.equals(url, assetIndex.url);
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
