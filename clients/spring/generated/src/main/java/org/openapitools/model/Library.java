package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
/**
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 */

@Schema(name = "Library", description = "Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-04T13:49:29.750648925Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class Library {

  private @Nullable String name;

  private Map<String, Object> downloads = new HashMap<>();

  private Map<String, String> natives = new HashMap<>();

  private Map<String, Object> extract = new HashMap<>();

  private List<Map<String, Object>> rules = new ArrayList<>();

  public Library name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Maven-style coordinate of the library.
   * @return name
   */
  
  @Schema(name = "name", example = "net.minecraft:launchwrapper:1.5", description = "Maven-style coordinate of the library.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public @Nullable String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(@Nullable String name) {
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
  
  @Schema(name = "downloads", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("downloads")
  public Map<String, Object> getDownloads() {
    return downloads;
  }

  @JsonProperty("downloads")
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
  
  @Schema(name = "natives", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("natives")
  public Map<String, String> getNatives() {
    return natives;
  }

  @JsonProperty("natives")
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
  
  @Schema(name = "extract", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("extract")
  public Map<String, Object> getExtract() {
    return extract;
  }

  @JsonProperty("extract")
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
  
  @Schema(name = "rules", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("rules")
  public List<Map<String, Object>> getRules() {
    return rules;
  }

  @JsonProperty("rules")
  public void setRules(List<Map<String, Object>> rules) {
    this.rules = rules;
  }
    /**
    * A container for additional, undeclared properties.
    * This is a holder for any undeclared properties as specified with
    * the 'additionalProperties' keyword in the OAS document.
    */
    private Map<String, Object> additionalProperties;

    /**
    * Set the additional (undeclared) property with the specified name and value.
    * If the property does not already exist, create it otherwise replace it.
    */
    @JsonAnySetter
    public Library putAdditionalProperty(String key, Object value) {
        if (this.additionalProperties == null) {
            this.additionalProperties = new HashMap<String, Object>();
        }
        this.additionalProperties.put(key, value);
        return this;
    }

    /**
    * Return the additional (undeclared) property.
    */
    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }

    /**
    * Return the additional (undeclared) property with the specified name.
    */
    public Object getAdditionalProperty(String key) {
        if (this.additionalProperties == null) {
            return null;
        }
        return this.additionalProperties.get(key);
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
    Objects.equals(this.additionalProperties, library.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, downloads, natives, extract, rules, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Library {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    downloads: ").append(toIndentedString(downloads)).append("\n");
    sb.append("    natives: ").append(toIndentedString(natives)).append("\n");
    sb.append("    extract: ").append(toIndentedString(extract)).append("\n");
    sb.append("    rules: ").append(toIndentedString(rules)).append("\n");
    
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

