package org.openapitools.api

import org.openapitools.model.ArchivedMinecraftVersionInfo
import org.junit.jupiter.api.Test
import org.springframework.http.ResponseEntity

class DownloadApiTest {

    private val api: DownloadApiController = DownloadApiController()

    /**
     * To test DownloadApiController.getArchivedMinecraftVersionInfo
     *
     * @throws ApiException
     *          if the Api call fails
     */
    @Test
    fun getArchivedMinecraftVersionInfoTest() {
        val versionJsonId: kotlin.String = TODO()
        
        
        val response: ResponseEntity<ArchivedMinecraftVersionInfo> = api.getArchivedMinecraftVersionInfo(versionJsonId)

        // TODO: test validations
    }
}
