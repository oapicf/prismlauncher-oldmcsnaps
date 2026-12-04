# Org.OpenAPITools.Api.DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

| Method | HTTP request | Description |
|--------|--------------|-------------|
| [**GetArchivedMinecraftVersionInfo**](DefaultApi.md#getarchivedminecraftversioninfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info |
| [**GetOldMinecraftSnapshots**](DefaultApi.md#getoldminecraftsnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest |

<a id="getarchivedminecraftversioninfo"></a>
# **GetArchivedMinecraftVersionInfo**
> ArchivedMinecraftVersionInfo GetArchivedMinecraftVersionInfo (string versionJsonId)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.


### Parameters

| Name | Type | Description | Notes |
|------|------|-------------|-------|
| **versionJsonId** | **string** | Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. |  |

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Archived Minecraft version metadata |  -  |
| **404** | Archived version JSON not found |  -  |

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

<a id="getoldminecraftsnapshots"></a>
# **GetOldMinecraftSnapshots**
> OldSnapshotsManifest GetOldMinecraftSnapshots ()

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.


### Parameters
This endpoint does not need any parameter.
### Return type

[**OldSnapshotsManifest**](OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Old Minecraft snapshots manifest |  -  |

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

