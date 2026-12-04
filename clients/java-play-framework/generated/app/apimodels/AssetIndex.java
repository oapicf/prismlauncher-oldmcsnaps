package apimodels;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * Reference to the Minecraft asset index used by the version.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPlayFrameworkCodegen", date = "2026-12-04T13:47:37.535329474Z[Etc/UTC]", comments = "Generator version: 7.26.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class AssetIndex extends HashMap<String, Object>  {
  @JsonProperty("id")
  
  private String id;

  @JsonProperty("sha1")
  @Pattern(regexp="^[0-9a-fA-F]{40}$")

  private String sha1;

  @JsonProperty("size")
  @DecimalMin("0")

  private Long size;

  @JsonProperty("totalSize")
  @DecimalMin("0")

  private Long totalSize;

  @JsonProperty("url")
  @Valid

  private URI url;

  public AssetIndex id(String id) {
    this.id = id;
    return this;
  }

   /**
   * Get id
   * @return id
  **/
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public AssetIndex sha1(String sha1) {
    this.sha1 = sha1;
    return this;
  }

   /**
   * Get sha1
   * @return sha1
  **/
  public String getSha1() {
    return sha1;
  }

  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

  public AssetIndex size(Long size) {
    this.size = size;
    return this;
  }

   /**
   * Get size
   * minimum: 0
   * @return size
  **/
  public Long getSize() {
    return size;
  }

  public void setSize(Long size) {
    this.size = size;
  }

  public AssetIndex totalSize(Long totalSize) {
    this.totalSize = totalSize;
    return this;
  }

   /**
   * Get totalSize
   * minimum: 0
   * @return totalSize
  **/
  public Long getTotalSize() {
    return totalSize;
  }

  public void setTotalSize(Long totalSize) {
    this.totalSize = totalSize;
  }

  public AssetIndex url(URI url) {
    this.url = url;
    return this;
  }

   /**
   * Get url
   * @return url
  **/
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
        Objects.equals(url, assetIndex.url) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, sha1, size, totalSize, url, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

