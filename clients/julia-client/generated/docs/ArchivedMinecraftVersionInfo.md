# ArchivedMinecraftVersionInfo


## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**`id`** | **`String`** |  | [optional] [default to nothing]
**`type`** | **`String`** |  | [optional] [default to nothing]
**`time`** | **`String`** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to nothing]
**`releaseTime`** | **`String`** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to nothing]
**`assets`** | **`String`** |  | [optional] [default to nothing]
**`assetIndex`** | [**`*AssetIndex`**](AssetIndex.md) |  | [optional] [default to nothing]
**`mainClass`** | **`String`** |  | [optional] [default to nothing]
**`minecraftArguments`** | **`String`** | Legacy launcher argument template used by older version JSON files. | [optional] [default to nothing]
**`minimumLauncherVersion`** | **`Int64`** |  | [optional] [default to nothing]
**`libraries`** | [**`Vector{Library}`**](Library.md) |  | [optional] [default to nothing]


[[Back to Model list]](../README.md#models) [[Back to API list]](../README.md#api-endpoints) [[Back to README]](../README.md)


