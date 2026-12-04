# DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

|Method | HTTP request | Description|
|------------- | ------------- | -------------|
|[**getArchivedMinecraftVersionInfo**](#getarchivedminecraftversioninfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info|
|[**getOldMinecraftSnapshots**](#getoldminecraftsnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest|

# **getArchivedMinecraftVersionInfo**
> ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo()

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example

```typescript
import {
    DefaultApi,
    Configuration
} from './api';

const configuration = new Configuration();
const apiInstance = new DefaultApi(configuration);

let versionJsonId: string; //Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`. (default to undefined)

const { status, data } = await apiInstance.getArchivedMinecraftVersionInfo(
    versionJsonId
);
```

### Parameters

|Name | Type | Description  | Notes|
|------------- | ------------- | ------------- | -------------|
| **versionJsonId** | [**string**] | Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | defaults to undefined|


### Return type

**ArchivedMinecraftVersionInfo**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
|**200** | Archived Minecraft version metadata |  -  |
|**404** | Archived version JSON not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **getOldMinecraftSnapshots**
> OldSnapshotsManifest getOldMinecraftSnapshots()

Returns PrismLauncher\'s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example

```typescript
import {
    DefaultApi,
    Configuration
} from './api';

const configuration = new Configuration();
const apiInstance = new DefaultApi(configuration);

const { status, data } = await apiInstance.getOldMinecraftSnapshots();
```

### Parameters
This endpoint does not have any parameters.


### Return type

**OldSnapshotsManifest**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
|**200** | Old Minecraft snapshots manifest |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

