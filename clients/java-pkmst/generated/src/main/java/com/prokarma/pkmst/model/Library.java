package com.prokarma.pkmst.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * Response class to be returned by Api
 * @author pkmst
 *
 */
/**
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 */
@ApiModel(description = "Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.")

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPKMSTServerCodegen", date = "2026-12-04T13:47:36.171483977Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class Library extends HashMap<String, Object>  {
  @JsonProperty("name")
  private String name;

  @JsonProperty("downloads")
  
  private Map<String, Object> downloads = null;

  @JsonProperty("natives")
  
  private Map<String, String> natives = null;

  @JsonProperty("extract")
  
  private Map<String, Object> extract = null;

  @JsonProperty("rules")
  
  private List<Map<String, Object>> rules = null;

  public Library name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Maven-style coordinate of the library.
   * @return name
   */
  @ApiModelProperty(example = "net.minecraft:launchwrapper:1.5", value = "Maven-style coordinate of the library.")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Library downloads(Map<String, Object> downloads) {
    this.downloads = downloads;
    return this;
  }

  public Library putDownloadsItem(String key, Object downloadsItem) {
    if (this.downloads == null) {
      this.downloads = new HashMap<>();
    }
    this.downloads.put(key, downloadsItem);
    return this;
  }

  /**
   * Get downloads
   * @return downloads
   */
  @ApiModelProperty(value = "")
  public Map<String, Object> getDownloads() {
    return downloads;
  }

  public void setDownloads(Map<String, Object> downloads) {
    this.downloads = downloads;
  }

  public Library natives(Map<String, String> natives) {
    this.natives = natives;
    return this;
  }

  public Library putNativesItem(String key, String nativesItem) {
    if (this.natives == null) {
      this.natives = new HashMap<>();
    }
    this.natives.put(key, nativesItem);
    return this;
  }

  /**
   * Get natives
   * @return natives
   */
  @ApiModelProperty(value = "")
  public Map<String, String> getNatives() {
    return natives;
  }

  public void setNatives(Map<String, String> natives) {
    this.natives = natives;
  }

  public Library extract(Map<String, Object> extract) {
    this.extract = extract;
    return this;
  }

  public Library putExtractItem(String key, Object extractItem) {
    if (this.extract == null) {
      this.extract = new HashMap<>();
    }
    this.extract.put(key, extractItem);
    return this;
  }

  /**
   * Get extract
   * @return extract
   */
  @ApiModelProperty(value = "")
  public Map<String, Object> getExtract() {
    return extract;
  }

  public void setExtract(Map<String, Object> extract) {
    this.extract = extract;
  }

  public Library rules(List<Map<String, Object>> rules) {
    this.rules = rules;
    return this;
  }

  public Library addRulesItem(Map<String, Object> rulesItem) {
    if (this.rules == null) {
      this.rules = new ArrayList<>();
    }
    this.rules.add(rulesItem);
    return this;
  }

  /**
   * Get rules
   * @return rules
   */
  @ApiModelProperty(value = "")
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
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

