package org.openapitools.api.factories;

import org.openapitools.api.DownloadApiService;
import org.openapitools.api.impl.DownloadApiServiceImpl;

public class DownloadApiServiceFactory {
    private static final DownloadApiService service = new DownloadApiServiceImpl();

    public static DownloadApiService getDownloadApi() {
        return service;
    }
}
