# PrismLauncherOldMcSnapsClient::DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

| Method | HTTP request | Description |
| ------ | ------------ | ----------- |
| [**get_archived_minecraft_version_info**](DefaultApi.md#get_archived_minecraft_version_info) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info |
| [**get_old_minecraft_snapshots**](DefaultApi.md#get_old_minecraft_snapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest |


## get_archived_minecraft_version_info

> <ArchivedMinecraftVersionInfo> get_archived_minecraft_version_info(version_json_id)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Examples

```ruby
require 'time'
require 'prismlauncher_oldmcsnaps'

api_instance = PrismLauncherOldMcSnapsClient::DefaultApi.new
version_json_id = 'b1.9-pre3' # String | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.

begin
  # Get archived Minecraft version info
  result = api_instance.get_archived_minecraft_version_info(version_json_id)
  p result
rescue PrismLauncherOldMcSnapsClient::ApiError => e
  puts "Error when calling DefaultApi->get_archived_minecraft_version_info: #{e}"
end
```

#### Using the get_archived_minecraft_version_info_with_http_info variant

This returns an Array which contains the response data, status code and headers.

> <Array(<ArchivedMinecraftVersionInfo>, Integer, Hash)> get_archived_minecraft_version_info_with_http_info(version_json_id)

```ruby
begin
  # Get archived Minecraft version info
  data, status_code, headers = api_instance.get_archived_minecraft_version_info_with_http_info(version_json_id)
  p status_code # => 2xx
  p headers # => { ... }
  p data # => <ArchivedMinecraftVersionInfo>
rescue PrismLauncherOldMcSnapsClient::ApiError => e
  puts "Error when calling DefaultApi->get_archived_minecraft_version_info_with_http_info: #{e}"
end
```

### Parameters

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **version_json_id** | **String** | Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. |  |

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


## get_old_minecraft_snapshots

> <OldSnapshotsManifest> get_old_minecraft_snapshots

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Examples

```ruby
require 'time'
require 'prismlauncher_oldmcsnaps'

api_instance = PrismLauncherOldMcSnapsClient::DefaultApi.new

begin
  # Get old Minecraft snapshots manifest
  result = api_instance.get_old_minecraft_snapshots
  p result
rescue PrismLauncherOldMcSnapsClient::ApiError => e
  puts "Error when calling DefaultApi->get_old_minecraft_snapshots: #{e}"
end
```

#### Using the get_old_minecraft_snapshots_with_http_info variant

This returns an Array which contains the response data, status code and headers.

> <Array(<OldSnapshotsManifest>, Integer, Hash)> get_old_minecraft_snapshots_with_http_info

```ruby
begin
  # Get old Minecraft snapshots manifest
  data, status_code, headers = api_instance.get_old_minecraft_snapshots_with_http_info
  p status_code # => 2xx
  p headers # => { ... }
  p data # => <OldSnapshotsManifest>
rescue PrismLauncherOldMcSnapsClient::ApiError => e
  puts "Error when calling DefaultApi->get_old_minecraft_snapshots_with_http_info: #{e}"
end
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

