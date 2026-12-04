# ArchivedMinecraftVersionInfo

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **String** |  | [optional] [default to None]
**r#type** | **String** |  | [optional] [default to None]
**time** | **String** | Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to None]
**release_time** | **String** | Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to None]
**assets** | **String** |  | [optional] [default to None]
**asset_index** | [***models::AssetIndex**](AssetIndex.md) |  | [optional] [default to None]
**main_class** | **String** |  | [optional] [default to None]
**minecraft_arguments** | **String** | Legacy launcher argument template used by older version JSON files. | [optional] [default to None]
**minimum_launcher_version** | **i32** |  | [optional] [default to None]
**libraries** | [**Vec<models::Library>**](Library.md) |  | [optional] [default to None]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


