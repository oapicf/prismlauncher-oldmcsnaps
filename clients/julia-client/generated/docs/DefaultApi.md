# DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_archived_minecraft_version_info**](DefaultApi.md#get_archived_minecraft_version_info) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**get_old_minecraft_snapshots**](DefaultApi.md#get_old_minecraft_snapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


# **get_archived_minecraft_version_info**
> `get_archived_minecraft_version_info`(_api::`DefaultApi`, `version_json_id`::`String`; _mediaType=nothing) -> `ArchivedMinecraftVersionInfo`, `OpenAPI.Clients.ApiResponse` <br/>
> `get_archived_minecraft_version_info`(_api::`DefaultApi`, response_stream::`Channel`, `version_json_id`::`String`; _mediaType=nothing) -> `Channel`{ `ArchivedMinecraftVersionInfo` }, `OpenAPI.Clients.ApiResponse`

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Required Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **_api** | **`DefaultApi`** | API context | 
**`version_json_id`** | **`String`** | Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. |

### Return type

[**`ArchivedMinecraftVersionInfo`**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

# **get_old_minecraft_snapshots**
> `get_old_minecraft_snapshots`(_api::`DefaultApi`; _mediaType=nothing) -> `OldSnapshotsManifest`, `OpenAPI.Clients.ApiResponse` <br/>
> `get_old_minecraft_snapshots`(_api::`DefaultApi`, response_stream::`Channel`; _mediaType=nothing) -> `Channel`{ `OldSnapshotsManifest` }, `OpenAPI.Clients.ApiResponse`

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Required Parameters
This endpoint does not need any parameter.

### Return type

[**`OldSnapshotsManifest`**](OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

