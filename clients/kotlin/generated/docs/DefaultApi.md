# DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**getArchivedMinecraftVersionInfo**](DefaultApi.md#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info |
| [**getOldMinecraftSnapshots**](DefaultApi.md#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest |


<a id="getArchivedMinecraftVersionInfo"></a>
# **getArchivedMinecraftVersionInfo**
> ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(versionJsonId)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.

### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import org.openapitools.client.models.*

val apiInstance = DefaultApi()
val versionJsonId : kotlin.String = b1.9-pre3 // kotlin.String | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
try {
    val result : ArchivedMinecraftVersionInfo = apiInstance.getArchivedMinecraftVersionInfo(versionJsonId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#getArchivedMinecraftVersionInfo")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#getArchivedMinecraftVersionInfo")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **versionJsonId** | **kotlin.String**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | |

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="getOldMinecraftSnapshots"></a>
# **getOldMinecraftSnapshots**
> OldSnapshotsManifest getOldMinecraftSnapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import org.openapitools.client.models.*

val apiInstance = DefaultApi()
try {
    val result : OldSnapshotsManifest = apiInstance.getOldMinecraftSnapshots()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#getOldMinecraftSnapshots")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#getOldMinecraftSnapshots")
    e.printStackTrace()
}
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

