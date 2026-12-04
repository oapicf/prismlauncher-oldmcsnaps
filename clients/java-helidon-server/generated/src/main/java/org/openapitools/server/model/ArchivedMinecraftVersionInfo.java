package org.openapitools.server.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.server.model.AssetIndex;
import org.openapitools.server.model.Library;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;


/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */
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

    /**
     * Default constructor.
     */
    public ArchivedMinecraftVersionInfo() {
    // JSON-B / Jackson
    }

    /**
     * Create ArchivedMinecraftVersionInfo.
     *
     * @param id id
     * @param type type
     * @param time Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
     * @param releaseTime Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
     * @param assets assets
     * @param assetIndex assetIndex
     * @param mainClass mainClass
     * @param minecraftArguments Legacy launcher argument template used by older version JSON files.
     * @param minimumLauncherVersion minimumLauncherVersion
     * @param libraries libraries
     */
    public ArchivedMinecraftVersionInfo(
        String id, 
        String type, 
        String time, 
        String releaseTime, 
        String assets, 
        AssetIndex assetIndex, 
        String mainClass, 
        String minecraftArguments, 
        Integer minimumLauncherVersion, 
        List<Library> libraries
    ) {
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



    /**
     * Get id
     * @return id
     */
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get type
     * @return type
     */
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    /**
     * Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
     * @return time
     */
    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    /**
     * Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
     * @return releaseTime
     */
    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }

    /**
     * Get assets
     * @return assets
     */
    public String getAssets() {
        return assets;
    }

    public void setAssets(String assets) {
        this.assets = assets;
    }

    /**
     * Get assetIndex
     * @return assetIndex
     */
    public AssetIndex getAssetIndex() {
        return assetIndex;
    }

    public void setAssetIndex(AssetIndex assetIndex) {
        this.assetIndex = assetIndex;
    }

    /**
     * Get mainClass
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
     * Get minimumLauncherVersion
     * @return minimumLauncherVersion
     */
    public Integer getMinimumLauncherVersion() {
        return minimumLauncherVersion;
    }

    public void setMinimumLauncherVersion(Integer minimumLauncherVersion) {
        this.minimumLauncherVersion = minimumLauncherVersion;
    }

    /**
     * Get libraries
     * @return libraries
     */
    public List<Library> getLibraries() {
        return libraries;
    }

    public void setLibraries(List<Library> libraries) {
        this.libraries = libraries;
    }

    /**
      * Create a string representation of this pojo.
    **/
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

