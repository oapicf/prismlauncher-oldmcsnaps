
# ArchivedMinecraftVersionInfo

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  [optional] |
| **type** | **kotlin.String** |  |  [optional] |
| **time** | **kotlin.String** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional] |
| **releaseTime** | **kotlin.String** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional] |
| **assets** | **kotlin.String** |  |  [optional] |
| **assetIndex** | [**AssetIndex**](AssetIndex.md) |  |  [optional] |
| **mainClass** | **kotlin.String** |  |  [optional] |
| **minecraftArguments** | **kotlin.String** | Legacy launcher argument template used by older version JSON files. |  [optional] |
| **minimumLauncherVersion** | **kotlin.Int** |  |  [optional] |
| **libraries** | [**kotlin.collections.List&lt;Library&gt;**](Library.md) |  |  [optional] |



