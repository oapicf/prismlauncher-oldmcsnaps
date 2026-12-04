package apimodels;

import java.net.URI;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * OldSnapshot
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPlayFrameworkCodegen", date = "2026-12-04T13:47:37.535329474Z[Etc/UTC]", comments = "Generator version: 7.26.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class OldSnapshot   {
  @JsonProperty("id")
  @NotNull

  private String id;

  @JsonProperty("wiki")
  @NotNull
@Valid

  private URI wiki;

  @JsonProperty("url")
  @NotNull
@Valid

  private URI url;

  @JsonProperty("sha1")
  @NotNull
@Pattern(regexp="^[0-9a-fA-F]{40}$")

  private String sha1;

  @JsonProperty("size")
  @NotNull
@DecimalMin("0")

  private Long size;

  @JsonProperty("jar")
  @NotNull
@Valid

  private URI jar;

  public OldSnapshot id(String id) {
    this.id = id;
    return this;
  }

   /**
   * PrismLauncher's identifier for the Minecraft version.
   * @return id
  **/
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
  **/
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
  **/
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
  **/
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
  **/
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
  **/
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
    return Objects.equals(id, oldSnapshot.id) &&
        Objects.equals(wiki, oldSnapshot.wiki) &&
        Objects.equals(url, oldSnapshot.url) &&
        Objects.equals(sha1, oldSnapshot.sha1) &&
        Objects.equals(size, oldSnapshot.size) &&
        Objects.equals(jar, oldSnapshot.jar);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, wiki, url, sha1, size, jar);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

