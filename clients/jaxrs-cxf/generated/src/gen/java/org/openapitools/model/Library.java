package org.openapitools.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.validation.constraints.*;
import javax.validation.Valid;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 */
@ApiModel(description="Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.")

public class Library extends HashMap<String, Object> {
  
 /**
  * Maven-style coordinate of the library.
  */
  @ApiModelProperty(example = "net.minecraft:launchwrapper:1.5", value = "Maven-style coordinate of the library.")

  private String name;

  @ApiModelProperty(value = "")

  private Map<String, Object> downloads = new HashMap<>();

  @ApiModelProperty(value = "")

  private Map<String, String> natives = new HashMap<>();

  @ApiModelProperty(value = "")

  private Map<String, Object> extract = new HashMap<>();

  @ApiModelProperty(value = "")

  private List<Map<String, Object>> rules = new ArrayList<>();
 /**
   * Maven-style coordinate of the library.
   * @return name
  **/
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Library name(String name) {
    this.name = name;
    return this;
  }

 /**
   * Get downloads
   * @return downloads
  **/
  @JsonProperty("downloads")
  public Map<String, Object> getDownloads() {
    return downloads;
  }

  public void setDownloads(Map<String, Object> downloads) {
    this.downloads = downloads;
  }

  public Library downloads(Map<String, Object> downloads) {
    this.downloads = downloads;
    return this;
  }

  public Library putDownloadsItem(String key, Object downloadsItem) {
    this.downloads.put(key, downloadsItem);
    return this;
  }

 /**
   * Get natives
   * @return natives
  **/
  @JsonProperty("natives")
  public Map<String, String> getNatives() {
    return natives;
  }

  public void setNatives(Map<String, String> natives) {
    this.natives = natives;
  }

  public Library natives(Map<String, String> natives) {
    this.natives = natives;
    return this;
  }

  public Library putNativesItem(String key, String nativesItem) {
    this.natives.put(key, nativesItem);
    return this;
  }

 /**
   * Get extract
   * @return extract
  **/
  @JsonProperty("extract")
  public Map<String, Object> getExtract() {
    return extract;
  }

  public void setExtract(Map<String, Object> extract) {
    this.extract = extract;
  }

  public Library extract(Map<String, Object> extract) {
    this.extract = extract;
    return this;
  }

  public Library putExtractItem(String key, Object extractItem) {
    this.extract.put(key, extractItem);
    return this;
  }

 /**
   * Get rules
   * @return rules
  **/
  @JsonProperty("rules")
  public List<Map<String, Object>> getRules() {
    return rules;
  }

  public void setRules(List<Map<String, Object>> rules) {
    this.rules = rules;
  }

  public Library rules(List<Map<String, Object>> rules) {
    this.rules = rules;
    return this;
  }

  public Library addRulesItem(Map<String, Object> rulesItem) {
    this.rules.add(rulesItem);
    return this;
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
        Objects.equals(this.rules, library.rules) &&
        super.equals(o);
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
  private static String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

