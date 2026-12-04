# DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getArchivedMinecraftVersionInfo**](DefaultApi.md#getarchivedminecraftversioninfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info |
| [**getOldMinecraftSnapshots**](DefaultApi.md#getoldminecraftsnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest |



## getArchivedMinecraftVersionInfo

> ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(versionJsonId)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.

### Example

```ts
import {
  Configuration,
  DefaultApi,
} from '';
import type { GetArchivedMinecraftVersionInfoRequest } from '';

async function example() {
  console.log("🚀 Testing  SDK...");
  const api = new DefaultApi();

  const body = {
    // string | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
    versionJsonId: b1.9-pre3,
  } satisfies GetArchivedMinecraftVersionInfoRequest;

  try {
    const data = await api.getArchivedMinecraftVersionInfo(body);
    console.log(data);
  } catch (error) {
    console.error(error);
  }
}

// Run the test
example().catch(console.error);
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **versionJsonId** | `string` | Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | [Defaults to `undefined`] |

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Archived Minecraft version metadata |  -  |
| **404** | Archived version JSON not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## getOldMinecraftSnapshots

> OldSnapshotsManifest getOldMinecraftSnapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher\&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example

```ts
import {
  Configuration,
  DefaultApi,
} from '';
import type { GetOldMinecraftSnapshotsRequest } from '';

async function example() {
  console.log("🚀 Testing  SDK...");
  const api = new DefaultApi();

  try {
    const data = await api.getOldMinecraftSnapshots();
    console.log(data);
  } catch (error) {
    console.error(error);
  }
}

// Run the test
example().catch(console.error);
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**OldSnapshotsManifest**](OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Old Minecraft snapshots manifest |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

