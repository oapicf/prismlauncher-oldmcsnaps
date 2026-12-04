package org.openapitools.api.factories;

import org.openapitools.api.PrismLauncherApiService;
import org.openapitools.api.impl.PrismLauncherApiServiceImpl;

public class PrismLauncherApiServiceFactory {
    private static final PrismLauncherApiService service = new PrismLauncherApiServiceImpl();

    public static PrismLauncherApiService getPrismLauncherApi() {
        return service;
    }
}
