package org.openapitools.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.model.AssetIndex;
import org.openapitools.model.Library;
import javax.validation.constraints.*;
import javax.validation.Valid;

import io.swagger.annotations.ApiModelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */
@ApiModel(description="Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.")

public class ArchivedMinecraftVersionInfo extends HashMap<String, Object> {
  
  @ApiModelProperty(example = "b1.9-pre3", value = "")
  private String id;

  @ApiModelProperty(example = "snapshot", value = "")
  private String type;

 /**
  * Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  */
  @ApiModelProperty(example = "2011-10-06", value = "Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.")
  private String time;

 /**
  * Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  */
  @ApiModelProperty(example = "2011-10-06", value = "Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.")
  private String releaseTime;

  @ApiModelProperty(example = "pre-1.6", value = "")
  private String assets;

  @ApiModelProperty(value = "")
  @Valid
  private AssetIndex assetIndex;

  @ApiModelProperty(example = "net.minecraft.launchwrapper.Launch", value = "")
  private String mainClass;

 /**
  * Legacy launcher argument template used by older version JSON files.
  */
  @ApiModelProperty(value = "Legacy launcher argument template used by older version JSON files.")
  private String minecraftArguments;

  @ApiModelProperty(example = "4", value = "")
  private Integer minimumLauncherVersion;

  @ApiModelProperty(value = "")
  private List<Library> libraries = new ArrayList<>();
 /**
  * Get id
  * @return id
  */
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  /**
   * Sets the <code>id</code> property.
   */
 public void setId(String id) {
    this.id = id;
  }

  /**
   * Sets the <code>id</code> property.
   */
  public ArchivedMinecraftVersionInfo id(String id) {
    this.id = id;
    return this;
  }

 /**
  * Get type
  * @return type
  */
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  /**
   * Sets the <code>type</code> property.
   */
 public void setType(String type) {
    this.type = type;
  }

  /**
   * Sets the <code>type</code> property.
   */
  public ArchivedMinecraftVersionInfo type(String type) {
    this.type = type;
    return this;
  }

 /**
  * Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
  * @return time
  */
  @JsonProperty("time")
  public String getTime() {
    return time;
  }

  /**
   * Sets the <code>time</code> property.
   */
 public void setTime(String time) {
    this.time = time;
  }

  /**
   * Sets the <code>time</code> property.
   */
  public ArchivedMinecraftVersionInfo time(String time) {
    this.time = time;
    return this;
  }

 /**
  * Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
  * @return releaseTime
  */
  @JsonProperty("releaseTime")
  public String getReleaseTime() {
    return releaseTime;
  }

  /**
   * Sets the <code>releaseTime</code> property.
   */
 public void setReleaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
  }

  /**
   * Sets the <code>releaseTime</code> property.
   */
  public ArchivedMinecraftVersionInfo releaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
    return this;
  }

 /**
  * Get assets
  * @return assets
  */
  @JsonProperty("assets")
  public String getAssets() {
    return assets;
  }

  /**
   * Sets the <code>assets</code> property.
   */
 public void setAssets(String assets) {
    this.assets = assets;
  }

  /**
   * Sets the <code>assets</code> property.
   */
  public ArchivedMinecraftVersionInfo assets(String assets) {
    this.assets = assets;
    return this;
  }

 /**
  * Get assetIndex
  * @return assetIndex
  */
  @JsonProperty("assetIndex")
  public AssetIndex getAssetIndex() {
    return assetIndex;
  }

  /**
   * Sets the <code>assetIndex</code> property.
   */
 public void setAssetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
  }

  /**
   * Sets the <code>assetIndex</code> property.
   */
  public ArchivedMinecraftVersionInfo assetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
    return this;
  }

 /**
  * Get mainClass
  * @return mainClass
  */
  @JsonProperty("mainClass")
  public String getMainClass() {
    return mainClass;
  }

  /**
   * Sets the <code>mainClass</code> property.
   */
 public void setMainClass(String mainClass) {
    this.mainClass = mainClass;
  }

  /**
   * Sets the <code>mainClass</code> property.
   */
  public ArchivedMinecraftVersionInfo mainClass(String mainClass) {
    this.mainClass = mainClass;
    return this;
  }

 /**
  * Legacy launcher argument template used by older version JSON files.
  * @return minecraftArguments
  */
  @JsonProperty("minecraftArguments")
  public String getMinecraftArguments() {
    return minecraftArguments;
  }

  /**
   * Sets the <code>minecraftArguments</code> property.
   */
 public void setMinecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
  }

  /**
   * Sets the <code>minecraftArguments</code> property.
   */
  public ArchivedMinecraftVersionInfo minecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
    return this;
  }

 /**
  * Get minimumLauncherVersion
  * @return minimumLauncherVersion
  */
  @JsonProperty("minimumLauncherVersion")
  public Integer getMinimumLauncherVersion() {
    return minimumLauncherVersion;
  }

  /**
   * Sets the <code>minimumLauncherVersion</code> property.
   */
 public void setMinimumLauncherVersion(Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
  }

  /**
   * Sets the <code>minimumLauncherVersion</code> property.
   */
  public ArchivedMinecraftVersionInfo minimumLauncherVersion(Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
    return this;
  }

 /**
  * Get libraries
  * @return libraries
  */
  @JsonProperty("libraries")
  public List<Library> getLibraries() {
    return libraries;
  }

  /**
   * Sets the <code>libraries</code> property.
   */
 public void setLibraries(List<Library> libraries) {
    this.libraries = libraries;
  }

  /**
   * Sets the <code>libraries</code> property.
   */
  public ArchivedMinecraftVersionInfo libraries(List<Library> libraries) {
    this.libraries = libraries;
    return this;
  }

  /**
   * Adds a new item to the <code>libraries</code> list.
   */
  public ArchivedMinecraftVersionInfo addLibrariesItem(Library librariesItem) {
    this.libraries.add(librariesItem);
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
    ArchivedMinecraftVersionInfo archivedMinecraftVersionInfo = (ArchivedMinecraftVersionInfo) o;
    return super.equals(o) && Objects.equals(this.id, archivedMinecraftVersionInfo.id) &&
        Objects.equals(this.type, archivedMinecraftVersionInfo.type) &&
        Objects.equals(this.time, archivedMinecraftVersionInfo.time) &&
        Objects.equals(this.releaseTime, archivedMinecraftVersionInfo.releaseTime) &&
        Objects.equals(this.assets, archivedMinecraftVersionInfo.assets) &&
        Objects.equals(this.assetIndex, archivedMinecraftVersionInfo.assetIndex) &&
        Objects.equals(this.mainClass, archivedMinecraftVersionInfo.mainClass) &&
        Objects.equals(this.minecraftArguments, archivedMinecraftVersionInfo.minecraftArguments) &&
        Objects.equals(this.minimumLauncherVersion, archivedMinecraftVersionInfo.minimumLauncherVersion) &&
        Objects.equals(this.libraries, archivedMinecraftVersionInfo.libraries);
  }

  @Override
  public int hashCode() {
    return Objects.hash(super.hashCode(), id, super.hashCode(), type, super.hashCode(), time, super.hashCode(), releaseTime, super.hashCode(), assets, super.hashCode(), assetIndex, super.hashCode(), mainClass, super.hashCode(), minecraftArguments, super.hashCode(), minimumLauncherVersion, super.hashCode(), libraries);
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
  private static String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

