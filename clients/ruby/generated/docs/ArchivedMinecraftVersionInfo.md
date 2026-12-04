# PrismLauncherOldMcSnapsClient::ArchivedMinecraftVersionInfo

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **id** | **String** |  | [optional] |
| **type** | **String** |  | [optional] |
| **time** | **String** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] |
| **release_time** | **String** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] |
| **assets** | **String** |  | [optional] |
| **asset_index** | [**AssetIndex**](AssetIndex.md) |  | [optional] |
| **main_class** | **String** |  | [optional] |
| **minecraft_arguments** | **String** | Legacy launcher argument template used by older version JSON files. | [optional] |
| **minimum_launcher_version** | **Integer** |  | [optional] |
| **libraries** | [**Array&lt;Library&gt;**](Library.md) |  | [optional] |

## Example

```ruby
require 'prismlauncher_oldmcsnaps'

instance = PrismLauncherOldMcSnapsClient::ArchivedMinecraftVersionInfo.new(
  id: b1.9-pre3,
  type: snapshot,
  time: 2011-10-06,
  release_time: 2011-10-06,
  assets: pre-1.6,
  asset_index: null,
  main_class: net.minecraft.launchwrapper.Launch,
  minecraft_arguments: null,
  minimum_launcher_version: 4,
  libraries: null
)
```

