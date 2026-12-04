@isTest
private class OASDefaultApiTest {
    /**
     * Get archived Minecraft version info
     *
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
     */
    @isTest
    private static void getArchivedMinecraftVersionInfoTest() {
        HttpResponse res = new HttpResponse();
        res.setStatusCode(200);
        res.setStatus('OK');
        Test.setMock(HttpCalloutMock.class, new OASResponseMock(res));

        Map<String, Object> params = new Map<String, Object>{
            'versionJsonId' => b1.9-pre3
        };

        OASClient client;
        OASDefaultApi api;
        OASArchivedMinecraftVersionInfo response;
        OASArchivedMinecraftVersionInfo expectedResponse;
        String js = '';

        api = new OASDefaultApi(new OASClient());

        js = JSON.serialize(OASArchivedMinecraftVersionInfo.getExample());
        res.setHeader('Content-Type', 'application/json');
        res.setBody(js);
        expectedResponse = OASArchivedMinecraftVersionInfo.getExample();
        response = (OASArchivedMinecraftVersionInfo) api.getArchivedMinecraftVersionInfo(params);
        System.assertEquals(expectedResponse, response);
    }

    /**
     * Get old Minecraft snapshots manifest
     *
     * Returns PrismLauncher\&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     */
    @isTest
    private static void getOldMinecraftSnapshotsTest() {
        HttpResponse res = new HttpResponse();
        res.setStatusCode(200);
        res.setStatus('OK');
        Test.setMock(HttpCalloutMock.class, new OASResponseMock(res));

        OASClient client;
        OASDefaultApi api;
        OASOldSnapshotsManifest response;
        OASOldSnapshotsManifest expectedResponse;
        String js = '';

        api = new OASDefaultApi(new OASClient());

        js = JSON.serialize(OASOldSnapshotsManifest.getExample());
        res.setHeader('Content-Type', 'application/json');
        res.setBody(js);
        expectedResponse = OASOldSnapshotsManifest.getExample();
        response = (OASOldSnapshotsManifest) api.getOldMinecraftSnapshots();
        System.assertEquals(expectedResponse, response);
    }
}