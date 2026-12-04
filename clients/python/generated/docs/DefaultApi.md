# prismlauncheroldmcsnaps.DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_archived_minecraft_version_info**](DefaultApi.md#get_archived_minecraft_version_info) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**get_old_minecraft_snapshots**](DefaultApi.md#get_old_minecraft_snapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


# **get_archived_minecraft_version_info**
> ArchivedMinecraftVersionInfo get_archived_minecraft_version_info(version_json_id)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example


```python
import prismlauncheroldmcsnaps
from prismlauncheroldmcsnaps.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo
from prismlauncheroldmcsnaps.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://raw.githubusercontent.com
# See configuration.py for a list of all supported configuration parameters.
configuration = prismlauncheroldmcsnaps.Configuration(
    host = "https://raw.githubusercontent.com"
)


# Enter a context with an instance of the API client
with prismlauncheroldmcsnaps.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = prismlauncheroldmcsnaps.DefaultApi(api_client)
    version_json_id = 'b1.9-pre3' # str | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.

    try:
        # Get archived Minecraft version info
        api_response = api_instance.get_archived_minecraft_version_info(version_json_id)
        print("The response of DefaultApi->get_archived_minecraft_version_info:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling DefaultApi->get_archived_minecraft_version_info: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **version_json_id** | **str**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | 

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
**200** | Archived Minecraft version metadata |  -  |
**404** | Archived version JSON not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_old_minecraft_snapshots**
> OldSnapshotsManifest get_old_minecraft_snapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example


```python
import prismlauncheroldmcsnaps
from prismlauncheroldmcsnaps.models.old_snapshots_manifest import OldSnapshotsManifest
from prismlauncheroldmcsnaps.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://raw.githubusercontent.com
# See configuration.py for a list of all supported configuration parameters.
configuration = prismlauncheroldmcsnaps.Configuration(
    host = "https://raw.githubusercontent.com"
)


# Enter a context with an instance of the API client
with prismlauncheroldmcsnaps.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = prismlauncheroldmcsnaps.DefaultApi(api_client)

    try:
        # Get old Minecraft snapshots manifest
        api_response = api_instance.get_old_minecraft_snapshots()
        print("The response of DefaultApi->get_old_minecraft_snapshots:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling DefaultApi->get_old_minecraft_snapshots: %s\n" % e)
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
**200** | Old Minecraft snapshots manifest |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

