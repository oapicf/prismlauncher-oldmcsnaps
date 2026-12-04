package org.openapitools.vertxweb.server.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Library extends HashMap<String, Object>  {
  
  private String name;
  private Map<String, Object> downloads = new HashMap<>();
  private Map<String, String> natives = new HashMap<>();
  private Map<String, Object> extract = new HashMap<>();
  private List<Map<String, Object>> rules = new ArrayList<>();

  public Library () {

  }

  public Library (String name, Map<String, Object> downloads, Map<String, String> natives, Map<String, Object> extract, List<Map<String, Object>> rules) {
    this.name = name;
    this.downloads = downloads;
    this.natives = natives;
    this.extract = extract;
    this.rules = rules;
  }

    
  @JsonProperty("name")
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }

    
  @JsonProperty("downloads")
  public Map<String, Object> getDownloads() {
    return downloads;
  }
  public void setDownloads(Map<String, Object> downloads) {
    this.downloads = downloads;
  }

    
  @JsonProperty("natives")
  public Map<String, String> getNatives() {
    return natives;
  }
  public void setNatives(Map<String, String> natives) {
    this.natives = natives;
  }

    
  @JsonProperty("extract")
  public Map<String, Object> getExtract() {
    return extract;
  }
  public void setExtract(Map<String, Object> extract) {
    this.extract = extract;
  }

    
  @JsonProperty("rules")
  public List<Map<String, Object>> getRules() {
    return rules;
  }
  public void setRules(List<Map<String, Object>> rules) {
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
    return super.equals(o) && Objects.equals(name, library.name) &&
        Objects.equals(downloads, library.downloads) &&
        Objects.equals(natives, library.natives) &&
        Objects.equals(extract, library.extract) &&
        Objects.equals(rules, library.rules);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), name, super.hashCode(), downloads, super.hashCode(), natives, super.hashCode(), extract, super.hashCode(), rules);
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
