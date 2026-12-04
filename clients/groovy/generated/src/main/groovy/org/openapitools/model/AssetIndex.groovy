package org.openapitools.model;

import groovy.transform.Canonical
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.net.URI;
import java.util.HashMap;

@Canonical
class AssetIndex {
    
    String id
    
    String sha1
    
    Long size
    
    Long totalSize
    
    URI url
}
