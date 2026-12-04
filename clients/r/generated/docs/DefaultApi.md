# DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**GetArchivedMinecraftVersionInfo**](DefaultApi.md#GetArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**GetOldMinecraftSnapshots**](DefaultApi.md#GetOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


# **GetArchivedMinecraftVersionInfo**
> ArchivedMinecraftVersionInfo GetArchivedMinecraftVersionInfo(version_json_id)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example
```R
library(openapi)

# Get archived Minecraft version info
#
# prepare function argument(s)
var_version_json_id <- "b1.9-pre3" # character | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.

api_instance <- DefaultApi$new()
# to save the result into a file, simply add the optional `data_file` parameter, e.g.
# result <- api_instance$GetArchivedMinecraftVersionInfo(var_version_json_iddata_file = "result.txt")
result <- api_instance$GetArchivedMinecraftVersionInfo(var_version_json_id)
dput(result)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **version_json_id** | **character**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | 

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

# **GetOldMinecraftSnapshots**
> OldSnapshotsManifest GetOldMinecraftSnapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example
```R
library(openapi)

# Get old Minecraft snapshots manifest
#

api_instance <- DefaultApi$new()
# to save the result into a file, simply add the optional `data_file` parameter, e.g.
# result <- api_instance$GetOldMinecraftSnapshots(data_file = "result.txt")
result <- api_instance$GetOldMinecraftSnapshots()
dput(result)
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

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Old Minecraft snapshots manifest |  -  |

