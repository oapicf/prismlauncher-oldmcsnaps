# DEFAULT_API

All URIs are relative to *https://raw.githubusercontent.com*

Feature | HTTP request | Description
------------- | ------------- | -------------
[**archived_minecraft_version_info**](DEFAULT_API.md#archived_minecraft_version_info) | **Get** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**old_minecraft_snapshots**](DEFAULT_API.md#old_minecraft_snapshots) | **Get** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


# **archived_minecraft_version_info**
> archived_minecraft_version_info (version_json_id: STRING_32 ): detachable ARCHIVED_MINECRAFT_VERSION_INFO


Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **version_json_id** | **STRING_32**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | [default to null]

### Return type

[**ARCHIVED_MINECRAFT_VERSION_INFO**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **old_minecraft_snapshots**
> old_minecraft_snapshots : detachable OLD_SNAPSHOTS_MANIFEST


Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.


### Parameters
This endpoint does not need any parameter.

### Return type

[**OLD_SNAPSHOTS_MANIFEST**](OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

