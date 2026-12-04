package org.openapitools.api;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

import java.util.Set;
import java.util.HashSet;

import org.openapitools.api.impl.PrismLauncherApiServiceImpl;
import org.openapitools.api.impl.DownloadApiServiceImpl;

@ApplicationPath("")
public class RestApplication extends Application {


    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<Class<?>>();
        resources.add(PrismLauncherApiServiceImpl.class);
        resources.add(DownloadApiServiceImpl.class);

        return resources;
    }




}