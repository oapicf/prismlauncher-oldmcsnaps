package org.openapitools.model;

import groovy.transform.Canonical
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.openapitools.model.AssetIndex;
import org.openapitools.model.Library;

@Canonical
class ArchivedMinecraftVersionInfo {
    
    String id
    
    String type
    /* Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. */
    String time
    /* Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. */
    String releaseTime
    
    String assets
    
    AssetIndex assetIndex
    
    String mainClass
    /* Legacy launcher argument template used by older version JSON files. */
    String minecraftArguments
    
    Integer minimumLauncherVersion
    
    List<Library> libraries = new ArrayList<>()
}
