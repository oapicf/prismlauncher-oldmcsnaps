package org.openapitools.vertxweb.server.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.vertxweb.server.model.AssetIndex;
import org.openapitools.vertxweb.server.model.Library;

/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 **/
@JsonInclude(JsonInclude.Include.NON_NULL)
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

  public ArchivedMinecraftVersionInfo () {

  }

  public ArchivedMinecraftVersionInfo (String id, String type, String time, String releaseTime, String assets, AssetIndex assetIndex, String mainClass, String minecraftArguments, Integer minimumLauncherVersion, List<Library> libraries) {
    this.id = id;
    this.type = type;
    this.time = time;
    this.releaseTime = releaseTime;
    this.assets = assets;
    this.assetIndex = assetIndex;
    this.mainClass = mainClass;
    this.minecraftArguments = minecraftArguments;
    this.minimumLauncherVersion = minimumLauncherVersion;
    this.libraries = libraries;
  }

    
  @JsonProperty("id")
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }

    
  @JsonProperty("type")
  public String getType() {
    return type;
  }
  public void setType(String type) {
    this.type = type;
  }

    
  @JsonProperty("time")
  public String getTime() {
    return time;
  }
  public void setTime(String time) {
    this.time = time;
  }

    
  @JsonProperty("releaseTime")
  public String getReleaseTime() {
    return releaseTime;
  }
  public void setReleaseTime(String releaseTime) {
    this.releaseTime = releaseTime;
  }

    
  @JsonProperty("assets")
  public String getAssets() {
    return assets;
  }
  public void setAssets(String assets) {
    this.assets = assets;
  }

    
  @JsonProperty("assetIndex")
  public AssetIndex getAssetIndex() {
    return assetIndex;
  }
  public void setAssetIndex(AssetIndex assetIndex) {
    this.assetIndex = assetIndex;
  }

    
  @JsonProperty("mainClass")
  public String getMainClass() {
    return mainClass;
  }
  public void setMainClass(String mainClass) {
    this.mainClass = mainClass;
  }

    
  @JsonProperty("minecraftArguments")
  public String getMinecraftArguments() {
    return minecraftArguments;
  }
  public void setMinecraftArguments(String minecraftArguments) {
    this.minecraftArguments = minecraftArguments;
  }

    
  @JsonProperty("minimumLauncherVersion")
  public Integer getMinimumLauncherVersion() {
    return minimumLauncherVersion;
  }
  public void setMinimumLauncherVersion(Integer minimumLauncherVersion) {
    this.minimumLauncherVersion = minimumLauncherVersion;
  }

    
  @JsonProperty("libraries")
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
    return super.equals(o) && Objects.equals(id, archivedMinecraftVersionInfo.id) &&
        Objects.equals(type, archivedMinecraftVersionInfo.type) &&
        Objects.equals(time, archivedMinecraftVersionInfo.time) &&
        Objects.equals(releaseTime, archivedMinecraftVersionInfo.releaseTime) &&
        Objects.equals(assets, archivedMinecraftVersionInfo.assets) &&
        Objects.equals(assetIndex, archivedMinecraftVersionInfo.assetIndex) &&
        Objects.equals(mainClass, archivedMinecraftVersionInfo.mainClass) &&
        Objects.equals(minecraftArguments, archivedMinecraftVersionInfo.minecraftArguments) &&
        Objects.equals(minimumLauncherVersion, archivedMinecraftVersionInfo.minimumLauncherVersion) &&
        Objects.equals(libraries, archivedMinecraftVersionInfo.libraries);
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
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}
