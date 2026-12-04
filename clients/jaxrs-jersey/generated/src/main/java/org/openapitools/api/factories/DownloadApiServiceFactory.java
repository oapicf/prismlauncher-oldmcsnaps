package org.openapitools.api.factories;

import org.openapitools.api.DownloadApiService;
import org.openapitools.api.impl.DownloadApiServiceImpl;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJerseyServerCodegen", date = "2026-12-04T13:47:47.080317153Z[Etc/UTC]", comments = "Generator version: 7.26.0")
public class DownloadApiServiceFactory {
    private static final DownloadApiService service = new DownloadApiServiceImpl();

    public static DownloadApiService getDownloadApi() {
        return service;
    }
}
