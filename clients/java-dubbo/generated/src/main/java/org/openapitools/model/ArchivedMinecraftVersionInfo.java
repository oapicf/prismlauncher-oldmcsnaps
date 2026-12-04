package org.openapitools.model;

import org.openapitools.model.AnyType;
import org.openapitools.model.AssetIndex;
import org.openapitools.model.Library;
import java.util.*;
import java.util.Objects;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;
import javax.annotation.Generated;
import java.time.*;
import java.math.*;
@Generated(value = "org.openapitools.codegen.languages.JavaDubboServerCodegen", comments = "Generator version: 7.26.0")

/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */
public class ArchivedMinecraftVersionInfo extends HashMap<String, AnyType> {
  private static final long serialVersionUID = 1L;

  @JsonProperty("id")
  private String id;

  @JsonProperty("type")
  private String type;

  /**
   * Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
   */
  @JsonProperty("time")
  private String time;

  /**
   * Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
   */
  @JsonProperty("releaseTime")
  private String releaseTime;

  @JsonProperty("assets")
  private String assets;

  @JsonProperty("assetIndex")
  private AssetIndex assetIndex;

  @JsonProperty("mainClass")
  private String mainClass;

  /**
   * Legacy launcher argument template used by older version JSON files.
   */
  @JsonProperty("minecraftArguments")
  private String minecraftArguments;

  @JsonProperty("minimumLauncherVersion")
  private Integer minimumLauncherVersion;

  @JsonProperty("libraries")
  private List<Library> libraries = new ArrayList<>();

  /**
   * 
   * @return id
   */
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  /**
   * 
   * @return type
   */
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  /**
   * Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
   * @return time
   */
  public String getTime() {
    return time;
  }

  public void setTime(String time) {
    this.time = time;
  }

  /**
   * Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
   * @return releaseTime
   */
  public String getReleaseTime() {
    return releaseTime;
  }

  public void setReleaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
  }

  /**
   * 
   * @return assets
   */
  public String getAssets() {
    return assets;
  }

  public void setAssets(String assets) {
    this.assets = assets;
  }

  /**
   * 
   * @return assetIndex
   */
  public AssetIndex getAssetIndex() {
    return assetIndex;
  }

  public void setAssetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
  }

  /**
   * 
   * @return mainClass
   */
  public String getMainClass() {
    return mainClass;
  }

  public void setMainClass(String mainClass) {
    this.mainClass = mainClass;
  }

  /**
   * Legacy launcher argument template used by older version JSON files.
   * @return minecraftArguments
   */
  public String getMinecraftArguments() {
    return minecraftArguments;
  }

  public void setMinecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
  }

  /**
   * 
   * @return minimumLauncherVersion
   */
  public Integer getMinimumLauncherVersion() {
    return minimumLauncherVersion;
  }

  public void setMinimumLauncherVersion(Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
  }

  /**
   * 
   * @return libraries
   */
  public List<Library> getLibraries() {
    return libraries;
  }

  public void setLibraries(List<Library> libraries) {
    this.libraries = libraries;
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
        Objects.equals(this.libraries, archivedMinecraftVersionInfo.libraries) && super.equals(o);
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
