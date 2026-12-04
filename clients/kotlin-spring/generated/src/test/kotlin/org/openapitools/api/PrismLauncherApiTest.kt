package org.openapitools.api

import org.openapitools.model.OldSnapshotsManifest
import org.junit.jupiter.api.Test
import org.springframework.http.ResponseEntity

class PrismLauncherApiTest {

    private val api: PrismLauncherApiController = PrismLauncherApiController()

    /**
     * To test PrismLauncherApiController.getOldMinecraftSnapshots
     *
     * @throws ApiException
     *          if the Api call fails
     */
    @Test
    fun getOldMinecraftSnapshotsTest() {
        
        
        val response: ResponseEntity<OldSnapshotsManifest> = api.getOldMinecraftSnapshots()

        // TODO: test validations
    }
}
