package org.openapitools.server.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;


/**
 * Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 */
public class Library extends HashMap<String, Object>  {

    private String name;
    private Map<String, Object> downloads = new HashMap<>();
    private Map<String, String> natives = new HashMap<>();
    private Map<String, Object> extract = new HashMap<>();
    private List<Map<String, Object>> rules = new ArrayList<>();

    /**
     * Default constructor.
     */
    public Library() {
    // JSON-B / Jackson
    }

    /**
     * Create Library.
     *
     * @param name Maven-style coordinate of the library.
     * @param downloads downloads
     * @param natives natives
     * @param extract extract
     * @param rules rules
     */
    public Library(
        String name, 
        Map<String, Object> downloads, 
        Map<String, String> natives, 
        Map<String, Object> extract, 
        List<Map<String, Object>> rules
    ) {
        this.name = name;
        this.downloads = downloads;
        this.natives = natives;
        this.extract = extract;
        this.rules = rules;
    }



    /**
     * Maven-style coordinate of the library.
     * @return name
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get downloads
     * @return downloads
     */
    public Map<String, Object> getDownloads() {
        return downloads;
    }

    public void setDownloads(Map<String, Object> downloads) {
        this.downloads = downloads;
    }

    /**
     * Get natives
     * @return natives
     */
    public Map<String, String> getNatives() {
        return natives;
    }

    public void setNatives(Map<String, String> natives) {
        this.natives = natives;
    }

    /**
     * Get extract
     * @return extract
     */
    public Map<String, Object> getExtract() {
        return extract;
    }

    public void setExtract(Map<String, Object> extract) {
        this.extract = extract;
    }

    /**
     * Get rules
     * @return rules
     */
    public List<Map<String, Object>> getRules() {
        return rules;
    }

    public void setRules(List<Map<String, Object>> rules) {
        this.rules = rules;
    }

    /**
      * Create a string representation of this pojo.
    **/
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
    private static String toIndentedString(Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}

