# archived_minecraft_version_info_t

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **char \*** |  | [optional] 
**type** | **char \*** |  | [optional] 
**time** | **char \*** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**release_time** | **char \*** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**assets** | **char \*** |  | [optional] 
**asset_index** | **asset_index_t \*** |  | [optional] 
**main_class** | **char \*** |  | [optional] 
**minecraft_arguments** | **char \*** | Legacy launcher argument template used by older version JSON files. | [optional] 
**minimum_launcher_version** | **int** |  | [optional] 
**libraries** | [**list_t**](library.md) \* |  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


