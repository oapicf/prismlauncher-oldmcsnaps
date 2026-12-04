package org.openapitools.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.model.AssetIndex;
import org.openapitools.model.Library;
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
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 **/
@ApiModel(description = "Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.")
@JsonTypeName("ArchivedMinecraftVersionInfo")
@JsonFormat(shape=JsonFormat.Shape.OBJECT)
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-04T13:47:52.633378974Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class ArchivedMinecraftVersionInfo extends HashMap<String, Object>  {
  private String id;
  private String type;
  private String time;
  private String releaseTime;
  private String assets;
  private AssetIndex assetIndex;
  private String mainClass;
  private String minecraftArguments;
  private Integer minimumLauncherVersion;
  private List<Library> libraries = new ArrayList<>();

  public ArchivedMinecraftVersionInfo() {
  }

  /**
   **/
  public ArchivedMinecraftVersionInfo id(String id) {
    this.id = id;
    return this;
  }

  
  @ApiModelProperty(example = "b1.9-pre3", value = "")
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(String id) {
    this.id = id;
  }

  /**
   **/
  public ArchivedMinecraftVersionInfo type(String type) {
    this.type = type;
    return this;
  }

  
  @ApiModelProperty(example = "snapshot", value = "")
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  @JsonProperty("type")
  public void setType(String type) {
    this.type = type;
  }

  /**
   * Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
   **/
  public ArchivedMinecraftVersionInfo time(String time) {
    this.time = time;
    return this;
  }

  
  @ApiModelProperty(example = "2011-10-06", value = "Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.")
  @JsonProperty("time")
  public String getTime() {
    return time;
  }

  @JsonProperty("time")
  public void setTime(String time) {
    this.time = time;
  }

  /**
   * Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
   **/
  public ArchivedMinecraftVersionInfo releaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
    return this;
  }

  
  @ApiModelProperty(example = "2011-10-06", value = "Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.")
  @JsonProperty("releaseTime")
  public String getReleaseTime() {
    return releaseTime;
  }

  @JsonProperty("releaseTime")
  public void setReleaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
  }

  /**
   **/
  public ArchivedMinecraftVersionInfo assets(String assets) {
    this.assets = assets;
    return this;
  }

  
  @ApiModelProperty(example = "pre-1.6", value = "")
  @JsonProperty("assets")
  public String getAssets() {
    return assets;
  }

  @JsonProperty("assets")
  public void setAssets(String assets) {
    this.assets = assets;
  }

  /**
   **/
  public ArchivedMinecraftVersionInfo assetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
    return this;
  }

  
  @ApiModelProperty(value = "")
  @JsonProperty("assetIndex")
  @Valid public AssetIndex getAssetIndex() {
    return assetIndex;
  }

  @JsonProperty("assetIndex")
  public void setAssetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
  }

  /**
   **/
  public ArchivedMinecraftVersionInfo mainClass(String mainClass) {
    this.mainClass = mainClass;
    return this;
  }

  
  @ApiModelProperty(example = "net.minecraft.launchwrapper.Launch", value = "")
  @JsonProperty("mainClass")
  public String getMainClass() {
    return mainClass;
  }

  @JsonProperty("mainClass")
  public void setMainClass(String mainClass) {
    this.mainClass = mainClass;
  }

  /**
   * Legacy launcher argument template used by older version JSON files.
   **/
  public ArchivedMinecraftVersionInfo minecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
    return this;
  }

  
  @ApiModelProperty(value = "Legacy launcher argument template used by older version JSON files.")
  @JsonProperty("minecraftArguments")
  public String getMinecraftArguments() {
    return minecraftArguments;
  }

  @JsonProperty("minecraftArguments")
  public void setMinecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
  }

  /**
   **/
  public ArchivedMinecraftVersionInfo minimumLauncherVersion(Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
    return this;
  }

  
  @ApiModelProperty(example = "4", value = "")
  @JsonProperty("minimumLauncherVersion")
  public Integer getMinimumLauncherVersion() {
    return minimumLauncherVersion;
  }

  @JsonProperty("minimumLauncherVersion")
  public void setMinimumLauncherVersion(Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
  }

  /**
   **/
  public ArchivedMinecraftVersionInfo libraries(List<Library> libraries) {
    this.libraries = libraries;
    return this;
  }

  
  @ApiModelProperty(value = "")
  @JsonProperty("libraries")
  public List<@Valid Library> getLibraries() {
    return libraries;
  }

  @JsonProperty("libraries")
  public void setLibraries(List<Library> libraries) {
    this.libraries = libraries;
  }

  public ArchivedMinecraftVersionInfo addLibrariesItem(Library librariesItem) {
    if (this.libraries == null) {
      this.libraries = new ArrayList<>();
    }

    this.libraries.add(librariesItem);
    return this;
  }

  public ArchivedMinecraftVersionInfo removeLibrariesItem(Library librariesItem) {
    if (librariesItem != null && this.libraries != null) {
      this.libraries.remove(librariesItem);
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
  public ArchivedMinecraftVersionInfo putAdditionalProperty(String key, Object value) {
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
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, time, releaseTime, assets, assetIndex, mainClass, minecraftArguments, minimumLauncherVersion, libraries, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ArchivedMinecraftVersionInfo {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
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
