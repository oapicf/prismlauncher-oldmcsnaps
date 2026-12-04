package org.openapitools.api.factories;

import org.openapitools.api.PrismLauncherApiService;
import org.openapitools.api.impl.PrismLauncherApiServiceImpl;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJerseyServerCodegen", date = "2026-12-04T13:47:47.080317153Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class PrismLauncherApiServiceFactory {
    private static final PrismLauncherApiService service = new PrismLauncherApiServiceImpl();

    public static PrismLauncherApiService getPrismLauncherApi() {
        return service;
    }
}
