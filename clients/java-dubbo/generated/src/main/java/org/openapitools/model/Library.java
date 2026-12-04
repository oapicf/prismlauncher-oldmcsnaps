package org.openapitools.model;

import org.openapitools.model.AnyType;
import java.util.*;
import java.util.Objects;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;
import javax.annotation.Generated;
import java.time.*;
import java.math.*;
@Generated(value = "org.openapitools.codegen.languages.JavaDubboServerCodegen", comments = "Generator version: 7.26.0")

/**
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 */
public class Library extends HashMap<String, AnyType> {
  private static final long serialVersionUID = 1L;

  /**
   * Maven-style coordinate of the library.
   */
  @JsonProperty("name")
  private String name;

  @JsonProperty("downloads")
  private Map<String, AnyType> downloads = new HashMap<>();

  @JsonProperty("natives")
  private Map<String, String> natives = new HashMap<>();

  @JsonProperty("extract")
  private Map<String, AnyType> extract = new HashMap<>();

  @JsonProperty("rules")
  private List<Map<String, AnyType>> rules = new ArrayList<>();

  /**
   * Maven-style coordinate of the library.
   * @return name
   */
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  /**
   * 
   * @return downloads
   */
  public Map<String, AnyType> getDownloads() {
    return downloads;
  }

  public void setDownloads(Map<String, AnyType> downloads) {
    this.downloads = downloads;
  }

  /**
   * 
   * @return natives
   */
  public Map<String, String> getNatives() {
    return natives;
  }

  public void setNatives(Map<String, String> natives) {
    this.natives = natives;
  }

  /**
   * 
   * @return extract
   */
  public Map<String, AnyType> getExtract() {
    return extract;
  }

  public void setExtract(Map<String, AnyType> extract) {
    this.extract = extract;
  }

  /**
   * 
   * @return rules
   */
  public List<Map<String, AnyType>> getRules() {
    return rules;
  }

  public void setRules(List<Map<String, AnyType>> rules) {
    this.rules = rules;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Library library = (Library) o;
    return Objects.equals(this.name, library.name) &&
        Objects.equals(this.downloads, library.downloads) &&
        Objects.equals(this.natives, library.natives) &&
        Objects.equals(this.extract, library.extract) &&
        Objects.equals(this.rules, library.rules) && super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, downloads, natives, extract, rules, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Library {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    downloads: ").append(toIndentedString(downloads)).append("\n");
    sb.append("    natives: ").append(toIndentedString(natives)).append("\n");
    sb.append("    extract: ").append(toIndentedString(extract)).append("\n");
    sb.append("    rules: ").append(toIndentedString(rules)).append("\n");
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
