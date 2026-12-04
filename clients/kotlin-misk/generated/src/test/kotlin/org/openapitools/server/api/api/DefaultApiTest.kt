package org.openapitools.server.api.api

import misk.testing.MiskTestModule
import jakarta.inject.Inject
import misk.testing.MiskTest
import org.junit.jupiter.api.Test
import misk.web.HttpCall
import misk.web.PathParam
import misk.web.QueryParam
import misk.web.RequestBody
import misk.web.RequestHeader
import org.openapitools.server.api.model.ArchivedMinecraftVersionInfo
import org.openapitools.server.api.model.OldSnapshotsManifest

@MiskTest(startService = true)
internal class DefaultApiTest {

    @Suppress("unused")
    @MiskTestModule
    private val module = MiskTestModule()

    @Inject private lateinit var defaultApi: DefaultApiAction

    /**
     * To test DefaultApiAction.getArchivedMinecraftVersionInfo
     */
    @Test
    fun `should handle getArchivedMinecraftVersionInfo`() {
        val versionJsonId = TODO()
        val response: ArchivedMinecraftVersionInfo = defaultApi.getArchivedMinecraftVersionInfo(versionJsonId)
    }

    /**
     * To test DefaultApiAction.getOldMinecraftSnapshots
     */
    @Test
    fun `should handle getOldMinecraftSnapshots`() {
        val response: OldSnapshotsManifest = defaultApi.getOldMinecraftSnapshots()
    }
}
