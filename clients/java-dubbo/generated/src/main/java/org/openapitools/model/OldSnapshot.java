package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;
import javax.annotation.Generated;
import java.time.*;
import java.math.*;
@Generated(value = "org.openapitools.codegen.languages.JavaDubboServerCodegen", comments = "Generator version: 7.26.0")

public class OldSnapshot implements Serializable {
  private static final long serialVersionUID = 1L;

  /**
   * PrismLauncher&#39;s identifier for the Minecraft version.
   */
  @JsonProperty("id")
  private String id;

  /**
   * Minecraft Wiki page for the version.
   */
  @JsonProperty("wiki")
  private URI wiki;

  /**
   * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.
   */
  @JsonProperty("url")
  private URI url;

  /**
   * SHA-1 digest of the archived client JAR.
   */
  @JsonProperty("sha1")
  private String sha1;

  /**
   * Size of the archived client JAR in bytes.
   */
  @JsonProperty("size")
  private Long size;

  /**
   * Direct URL of the archived Minecraft client JAR.
   */
  @JsonProperty("jar")
  private URI jar;

  /**
   * PrismLauncher&#39;s identifier for the Minecraft version.
   * @return id
   */
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  /**
   * Minecraft Wiki page for the version.
   * @return wiki
   */
  public URI getWiki() {
    return wiki;
  }

  public void setWiki(URI wiki) {
    this.wiki = wiki;
  }

  /**
   * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.
   * @return url
   */
  public URI getUrl() {
    return url;
  }

  public void setUrl(URI url) {
    this.url = url;
  }

  /**
   * SHA-1 digest of the archived client JAR.
   * @return sha1
   */
  public String getSha1() {
    return sha1;
  }

  public void setSha1(String sha1) {
    this.sha1 = sha1;
  }

  /**
   * Size of the archived client JAR in bytes.
   * @return size
   */
  public Long getSize() {
    return size;
  }

  public void setSize(Long size) {
    this.size = size;
  }

  /**
   * Direct URL of the archived Minecraft client JAR.
   * @return jar
   */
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
