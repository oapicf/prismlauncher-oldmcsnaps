package org.openapitools.model;

import groovy.transform.Canonical
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

@Canonical
class Library {
    /* Maven-style coordinate of the library. */
    String name
    
    Map<String, Object> downloads = new HashMap<>()
    
    Map<String, String> natives = new HashMap<>()
    
    Map<String, Object> extract = new HashMap<>()
    
    List<Map<String, Object>> rules = new ArrayList<>()
}
