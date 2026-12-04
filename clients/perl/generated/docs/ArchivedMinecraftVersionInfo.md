# WWW::OpenAPIClient::Object::ArchivedMinecraftVersionInfo

## Load the model package
```perl
use WWW::OpenAPIClient::Object::ArchivedMinecraftVersionInfo;
```

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **string** |  | [optional] 
**type** | **string** |  | [optional] 
**time** | **string** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**release_time** | **string** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**assets** | **string** |  | [optional] 
**asset_index** | [**AssetIndex**](AssetIndex.md) |  | [optional] 
**main_class** | **string** |  | [optional] 
**minecraft_arguments** | **string** | Legacy launcher argument template used by older version JSON files. | [optional] 
**minimum_launcher_version** | **int** |  | [optional] 
**libraries** | [**ARRAY[Library]**](Library.md) |  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


