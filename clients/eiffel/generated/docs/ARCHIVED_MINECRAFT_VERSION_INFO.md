# ARCHIVED_MINECRAFT_VERSION_INFO

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | [**STRING_32**](STRING_32.md) |  | [optional] [default to null]
**type** | [**STRING_32**](STRING_32.md) |  | [optional] [default to null]
**time** | [**STRING_32**](STRING_32.md) | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to null]
**release_time** | [**STRING_32**](STRING_32.md) | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to null]
**assets** | [**STRING_32**](STRING_32.md) |  | [optional] [default to null]
**asset_index** | [**ASSET_INDEX**](AssetIndex.md) |  | [optional] [default to null]
**main_class** | [**STRING_32**](STRING_32.md) |  | [optional] [default to null]
**minecraft_arguments** | [**STRING_32**](STRING_32.md) | Legacy launcher argument template used by older version JSON files. | [optional] [default to null]
**minimum_launcher_version** | **INTEGER_32** |  | [optional] [default to null]
**libraries** | [**LIST [LIBRARY]**](Library.md) |  | [optional] [default to null]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


