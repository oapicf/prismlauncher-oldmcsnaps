package org.openapitools.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.validation.constraints.*;
import javax.validation.Valid;

import io.swagger.annotations.*;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 **/
@ApiModel(description = "Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.")
@JsonTypeName("Library")
@JsonFormat(shape=JsonFormat.Shape.OBJECT)
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-04T13:47:52.633378974Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class Library extends HashMap<String, Object>  {
  private String name;
  private Map<String, Object> downloads = new HashMap<>();
  private Map<String, String> natives = new HashMap<>();
  private Map<String, Object> extract = new HashMap<>();
  private List<Map<String, Object>> rules = new ArrayList<>();

  public Library() {
  }

  /**
   * Maven-style coordinate of the library.
   **/
  public Library name(String name) {
    this.name = name;
    return this;
  }

  
  @ApiModelProperty(example = "net.minecraft:launchwrapper:1.5", value = "Maven-style coordinate of the library.")
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(String name) {
    this.name = name;
  }

  /**
   **/
  public Library downloads(Map<String, Object> downloads) {
    this.downloads = downloads;
    return this;
  }

  
  @ApiModelProperty(value = "")
  @JsonProperty("downloads")
  public Map<String, Object> getDownloads() {
    return downloads;
  }

  @JsonProperty("downloads")
  public void setDownloads(Map<String, Object> downloads) {
    this.downloads = downloads;
  }

  public Library putDownloadsItem(String key, Object downloadsItem) {
    if (this.downloads == null) {
      this.downloads = new HashMap<>();
    }

    this.downloads.put(key, downloadsItem);
    return this;
  }

  public Library removeDownloadsItem(String key) {
    if (this.downloads != null) {
      this.downloads.remove(key);
    }

    return this;
  }
  /**
   **/
  public Library natives(Map<String, String> natives) {
    this.natives = natives;
    return this;
  }

  
  @ApiModelProperty(value = "")
  @JsonProperty("natives")
  public Map<String, String> getNatives() {
    return natives;
  }

  @JsonProperty("natives")
  public void setNatives(Map<String, String> natives) {
    this.natives = natives;
  }

  public Library putNativesItem(String key, String nativesItem) {
    if (this.natives == null) {
      this.natives = new HashMap<>();
    }

    this.natives.put(key, nativesItem);
    return this;
  }

  public Library removeNativesItem(String key) {
    if (this.natives != null) {
      this.natives.remove(key);
    }

    return this;
  }
  /**
   **/
  public Library extract(Map<String, Object> extract) {
    this.extract = extract;
    return this;
  }

  
  @ApiModelProperty(value = "")
  @JsonProperty("extract")
  public Map<String, Object> getExtract() {
    return extract;
  }

  @JsonProperty("extract")
  public void setExtract(Map<String, Object> extract) {
    this.extract = extract;
  }

  public Library putExtractItem(String key, Object extractItem) {
    if (this.extract == null) {
      this.extract = new HashMap<>();
    }

    this.extract.put(key, extractItem);
    return this;
  }

  public Library removeExtractItem(String key) {
    if (this.extract != null) {
      this.extract.remove(key);
    }

    return this;
  }
  /**
   **/
  public Library rules(List<Map<String, Object>> rules) {
    this.rules = rules;
    return this;
  }

  
  @ApiModelProperty(value = "")
  @JsonProperty("rules")
  public List<Map<String, Object>> getRules() {
    return rules;
  }

  @JsonProperty("rules")
  public void setRules(List<Map<String, Object>> rules) {
    this.rules = rules;
  }

  public Library addRulesItem(Map<String, Object> rulesItem) {
    if (this.rules == null) {
      this.rules = new ArrayList<>();
    }

    this.rules.add(rulesItem);
    return this;
  }

  public Library removeRulesItem(Map<String, Object> rulesItem) {
    if (rulesItem != null && this.rules != null) {
      this.rules.remove(rulesItem);
    }

    return this;
  }
  /**
   * Set the additional (undeclared) property with the specified name and value.
   * Creates the property if it does not already exist, otherwise replaces it.
   * @param key the name of the property
   * @param value the value of the property
   * @return self reference
   */
  @JsonAnySetter
  public Library putAdditionalProperty(String key, Object value) {
    this.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) properties.
   * @return the additional (undeclared) properties
   */
  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return this;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   * @param key the name of the property
   * @return the additional (undeclared) property with the specified name
   */
  public Object getAdditionalProperty(String key) {
    return this.get(key);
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
