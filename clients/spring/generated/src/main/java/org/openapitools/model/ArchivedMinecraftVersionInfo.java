package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.AssetIndex;
import org.openapitools.model.Library;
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
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */

@Schema(name = "ArchivedMinecraftVersionInfo", description = "Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-04T13:49:29.750648925Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class ArchivedMinecraftVersionInfo {

  private @Nullable String id;

  private @Nullable String type;

  private @Nullable String time;

  private @Nullable String releaseTime;

  private @Nullable String assets;

  private @Nullable AssetIndex assetIndex;

  private @Nullable String mainClass;

  private @Nullable String minecraftArguments;

  private @Nullable Integer minimumLauncherVersion;

  private List<Library> libraries = new ArrayList<>();

  public ArchivedMinecraftVersionInfo id(@Nullable String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", example = "b1.9-pre3", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public @Nullable String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(@Nullable String id) {
    this.id = id;
  }

  public ArchivedMinecraftVersionInfo type(@Nullable String type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   */
  
  @Schema(name = "type", example = "snapshot", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("type")
  public @Nullable String getType() {
    return type;
  }

  @JsonProperty("type")
  public void setType(@Nullable String type) {
    this.type = type;
  }

  public ArchivedMinecraftVersionInfo time(@Nullable String time) {
    this.time = time;
    return this;
  }

  /**
   * Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
   * @return time
   */
  
  @Schema(name = "time", example = "2011-10-06", description = "Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("time")
  public @Nullable String getTime() {
    return time;
  }

  @JsonProperty("time")
  public void setTime(@Nullable String time) {
    this.time = time;
  }

  public ArchivedMinecraftVersionInfo releaseTime(@Nullable String releaseTime) {
    this.releaseTime = releaseTime;
    return this;
  }

  /**
   * Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
   * @return releaseTime
   */
  
  @Schema(name = "releaseTime", example = "2011-10-06", description = "Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("releaseTime")
  public @Nullable String getReleaseTime() {
    return releaseTime;
  }

  @JsonProperty("releaseTime")
  public void setReleaseTime(@Nullable String releaseTime) {
    this.releaseTime = releaseTime;
  }

  public ArchivedMinecraftVersionInfo assets(@Nullable String assets) {
    this.assets = assets;
    return this;
  }

  /**
   * Get assets
   * @return assets
   */
  
  @Schema(name = "assets", example = "pre-1.6", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("assets")
  public @Nullable String getAssets() {
    return assets;
  }

  @JsonProperty("assets")
  public void setAssets(@Nullable String assets) {
    this.assets = assets;
  }

  public ArchivedMinecraftVersionInfo assetIndex(@Nullable AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
    return this;
  }

  /**
   * Get assetIndex
   * @return assetIndex
   */
  @Valid 
  @Schema(name = "assetIndex", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("assetIndex")
  public @Nullable AssetIndex getAssetIndex() {
    return assetIndex;
  }

  @JsonProperty("assetIndex")
  public void setAssetIndex(@Nullable AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
  }

  public ArchivedMinecraftVersionInfo mainClass(@Nullable String mainClass) {
    this.mainClass = mainClass;
    return this;
  }

  /**
   * Get mainClass
   * @return mainClass
   */
  
  @Schema(name = "mainClass", example = "net.minecraft.launchwrapper.Launch", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("mainClass")
  public @Nullable String getMainClass() {
    return mainClass;
  }

  @JsonProperty("mainClass")
  public void setMainClass(@Nullable String mainClass) {
    this.mainClass = mainClass;
  }

  public ArchivedMinecraftVersionInfo minecraftArguments(@Nullable String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
    return this;
  }

  /**
   * Legacy launcher argument template used by older version JSON files.
   * @return minecraftArguments
   */
  
  @Schema(name = "minecraftArguments", description = "Legacy launcher argument template used by older version JSON files.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("minecraftArguments")
  public @Nullable String getMinecraftArguments() {
    return minecraftArguments;
  }

  @JsonProperty("minecraftArguments")
  public void setMinecraftArguments(@Nullable String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
  }

  public ArchivedMinecraftVersionInfo minimumLauncherVersion(@Nullable Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
    return this;
  }

  /**
   * Get minimumLauncherVersion
   * @return minimumLauncherVersion
   */
  
  @Schema(name = "minimumLauncherVersion", example = "4", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("minimumLauncherVersion")
  public @Nullable Integer getMinimumLauncherVersion() {
    return minimumLauncherVersion;
  }

  @JsonProperty("minimumLauncherVersion")
  public void setMinimumLauncherVersion(@Nullable Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
  }

  public ArchivedMinecraftVersionInfo libraries(List<Library> libraries) {
    this.libraries = libraries;
    return this;
  }

  public ArchivedMinecraftVersionInfo addLibrariesItem(Library librariesItem) {
    if (this.libraries == null) {
      this.libraries = new ArrayList<>();
    }
    this.libraries.add(librariesItem);
    return this;
  }

  /**
   * Get libraries
   * @return libraries
   */
  
  @Schema(name = "libraries", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("libraries")
  public List<Library> getLibraries() {
    return libraries;
  }

  @JsonProperty("libraries")
  public void setLibraries(List<Library> libraries) {
    this.libraries = libraries;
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
    public ArchivedMinecraftVersionInfo putAdditionalProperty(String key, Object value) {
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
    ArchivedMinecraftVersionInfo archivedMinecraftVersionInfo = (ArchivedMinecraftVersionInfo) o;
    return Objects.equals(this.id, archivedMinecraftVersionInfo.id) &&
        Objects.equals(this.type, archivedMinecraftVersionInfo.type) &&
        Objects.equals(this.time, archivedMinecraftVersionInfo.time) &&
        Objects.equals(this.releaseTime, archivedMinecraftVersionInfo.releaseTime) &&
        Objects.equals(this.assets, archivedMinecraftVersionInfo.assets) &&
        Objects.equals(this.assetIndex, archivedMinecraftVersionInfo.assetIndex) &&
        Objects.equals(this.mainClass, archivedMinecraftVersionInfo.mainClass) &&
        Objects.equals(this.minecraftArguments, archivedMinecraftVersionInfo.minecraftArguments) &&
        Objects.equals(this.minimumLauncherVersion, archivedMinecraftVersionInfo.minimumLauncherVersion) &&
        Objects.equals(this.libraries, archivedMinecraftVersionInfo.libraries) &&
    Objects.equals(this.additionalProperties, archivedMinecraftVersionInfo.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, time, releaseTime, assets, assetIndex, mainClass, minecraftArguments, minimumLauncherVersion, libraries, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ArchivedMinecraftVersionInfo {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    time: ").append(toIndentedString(time)).append("\n");
    sb.append("    releaseTime: ").append(toIndentedString(releaseTime)).append("\n");
    sb.append("    assets: ").append(toIndentedString(assets)).append("\n");
    sb.append("    assetIndex: ").append(toIndentedString(assetIndex)).append("\n");
    sb.append("    mainClass: ").append(toIndentedString(mainClass)).append("\n");
    sb.append("    minecraftArguments: ").append(toIndentedString(minecraftArguments)).append("\n");
    sb.append("    minimumLauncherVersion: ").append(toIndentedString(minimumLauncherVersion)).append("\n");
    sb.append("    libraries: ").append(toIndentedString(libraries)).append("\n");
    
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

