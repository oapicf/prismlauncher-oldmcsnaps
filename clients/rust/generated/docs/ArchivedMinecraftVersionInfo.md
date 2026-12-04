# ArchivedMinecraftVersionInfo

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | Option<**String**> |  | [optional]
**r#type** | Option<**String**> |  | [optional]
**time** | Option<**String**> | Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional]
**release_time** | Option<**String**> | Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional]
**assets** | Option<**String**> |  | [optional]
**asset_index** | Option<[**models::AssetIndex**](AssetIndex.md)> |  | [optional]
**main_class** | Option<**String**> |  | [optional]
**minecraft_arguments** | Option<**String**> | Legacy launcher argument template used by older version JSON files. | [optional]
**minimum_launcher_version** | Option<**i32**> |  | [optional]
**libraries** | Option<[**Vec<models::Library>**](Library.md)> |  | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


