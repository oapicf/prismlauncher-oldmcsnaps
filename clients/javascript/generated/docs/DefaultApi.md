# Prismlauncheroldmcsnaps.DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getArchivedMinecraftVersionInfo**](DefaultApi.md#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**getOldMinecraftSnapshots**](DefaultApi.md#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest



## getArchivedMinecraftVersionInfo

> ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(versionJsonId)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.

### Example

```javascript
import Prismlauncheroldmcsnaps from 'prismlauncheroldmcsnaps';

let apiInstance = new Prismlauncheroldmcsnaps.DefaultApi();
let versionJsonId = "b1.9-pre3"; // String | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
apiInstance.getArchivedMinecraftVersionInfo(versionJsonId, (error, data, response) => {
  if (error) {
    console.error(error);
  } else {
    console.log('API called successfully. Returned data: ' + data);
  }
});
```

### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **versionJsonId** | **String**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | 

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


## getOldMinecraftSnapshots

> OldSnapshotsManifest getOldMinecraftSnapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example

```javascript
import Prismlauncheroldmcsnaps from 'prismlauncheroldmcsnaps';

let apiInstance = new Prismlauncheroldmcsnaps.DefaultApi();
apiInstance.getOldMinecraftSnapshots((error, data, response) => {
  if (error) {
    console.error(error);
  } else {
    console.log('API called successfully. Returned data: ' + data);
  }
});
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**OldSnapshotsManifest**](OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

