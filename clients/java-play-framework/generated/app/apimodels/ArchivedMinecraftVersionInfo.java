package apimodels;

import apimodels.AssetIndex;
import apimodels.Library;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPlayFrameworkCodegen", date = "2026-12-04T13:47:37.535329474Z[Etc/UTC]", comments = "Generator version: 7.26.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ArchivedMinecraftVersionInfo extends HashMap<String, Object>  {
  @JsonProperty("id")
  
  private String id;

  @JsonProperty("type")
  
  private String type;

  @JsonProperty("time")
  
  private String time;

  @JsonProperty("releaseTime")
  
  private String releaseTime;

  @JsonProperty("assets")
  
  private String assets;

  @JsonProperty("assetIndex")
  @Valid

  private AssetIndex assetIndex;

  @JsonProperty("mainClass")
  
  private String mainClass;

  @JsonProperty("minecraftArguments")
  
  private String minecraftArguments;

  @JsonProperty("minimumLauncherVersion")
  
  private Integer minimumLauncherVersion;

  @JsonProperty("libraries")
  @Valid

  private List<Library> libraries = null;

  public ArchivedMinecraftVersionInfo id(String id) {
    this.id = id;
    return this;
  }

   /**
   * Get id
   * @return id
  **/
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public ArchivedMinecraftVersionInfo type(String type) {
    this.type = type;
    return this;
  }

   /**
   * Get type
   * @return type
  **/
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public ArchivedMinecraftVersionInfo time(String time) {
    this.time = time;
    return this;
  }

   /**
   * Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
   * @return time
  **/
  public String getTime() {
    return time;
  }

  public void setTime(String time) {
    this.time = time;
  }

  public ArchivedMinecraftVersionInfo releaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
    return this;
  }

   /**
   * Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
   * @return releaseTime
  **/
  public String getReleaseTime() {
    return releaseTime;
  }

  public void setReleaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
  }

  public ArchivedMinecraftVersionInfo assets(String assets) {
    this.assets = assets;
    return this;
  }

   /**
   * Get assets
   * @return assets
  **/
  public String getAssets() {
    return assets;
  }

  public void setAssets(String assets) {
    this.assets = assets;
  }

  public ArchivedMinecraftVersionInfo assetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
    return this;
  }

   /**
   * Get assetIndex
   * @return assetIndex
  **/
  public AssetIndex getAssetIndex() {
    return assetIndex;
  }

  public void setAssetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
  }

  public ArchivedMinecraftVersionInfo mainClass(String mainClass) {
    this.mainClass = mainClass;
    return this;
  }

   /**
   * Get mainClass
   * @return mainClass
  **/
  public String getMainClass() {
    return mainClass;
  }

  public void setMainClass(String mainClass) {
    this.mainClass = mainClass;
  }

  public ArchivedMinecraftVersionInfo minecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
    return this;
  }

   /**
   * Legacy launcher argument template used by older version JSON files.
   * @return minecraftArguments
  **/
  public String getMinecraftArguments() {
    return minecraftArguments;
  }

  public void setMinecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
  }

  public ArchivedMinecraftVersionInfo minimumLauncherVersion(Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
    return this;
  }

   /**
   * Get minimumLauncherVersion
   * @return minimumLauncherVersion
  **/
  public Integer getMinimumLauncherVersion() {
    return minimumLauncherVersion;
  }

  public void setMinimumLauncherVersion(Integer minimumLauncherVersion) {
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
  **/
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
    return Objects.equals(id, archivedMinecraftVersionInfo.id) &&
        Objects.equals(type, archivedMinecraftVersionInfo.type) &&
        Objects.equals(time, archivedMinecraftVersionInfo.time) &&
        Objects.equals(releaseTime, archivedMinecraftVersionInfo.releaseTime) &&
        Objects.equals(assets, archivedMinecraftVersionInfo.assets) &&
        Objects.equals(assetIndex, archivedMinecraftVersionInfo.assetIndex) &&
        Objects.equals(mainClass, archivedMinecraftVersionInfo.mainClass) &&
        Objects.equals(minecraftArguments, archivedMinecraftVersionInfo.minecraftArguments) &&
        Objects.equals(minimumLauncherVersion, archivedMinecraftVersionInfo.minimumLauncherVersion) &&
        Objects.equals(libraries, archivedMinecraftVersionInfo.libraries) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, time, releaseTime, assets, assetIndex, mainClass, minecraftArguments, minimumLauncherVersion, libraries, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

