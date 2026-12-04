package org.openapitools.vertxweb.server.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.net.URI;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OldSnapshot   {
  
  private String id;
  private URI wiki;
  private URI url;
  private String sha1;
  private Long size;
  private URI jar;

  public OldSnapshot () {

  }

  public OldSnapshot (String id, URI wiki, URI url, String sha1, Long size, URI jar) {
    this.id = id;
    this.wiki = wiki;
    this.url = url;
    this.sha1 = sha1;
    this.size = size;
    this.jar = jar;
  }

    
  @JsonProperty("id")
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }

    
  @JsonProperty("wiki")
  public URI getWiki() {
    return wiki;
  }
  public void setWiki(URI wiki) {
    this.wiki = wiki;
  }

    
  @JsonProperty("url")
  public URI getUrl() {
    return url;
  }
  public void setUrl(URI url) {
    this.url = url;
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

    
  @JsonProperty("jar")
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
