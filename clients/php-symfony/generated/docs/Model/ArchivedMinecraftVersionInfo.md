# ArchivedMinecraftVersionInfo

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **string** |  | [optional] 
**type** | **string** |  | [optional] 
**time** | **string** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**releaseTime** | **string** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**assets** | **string** |  | [optional] 
**assetIndex** | [**OpenAPI\Server\Model\AssetIndex**](AssetIndex.md) |  | [optional] 
**mainClass** | **string** |  | [optional] 
**minecraftArguments** | **string** | Legacy launcher argument template used by older version JSON files. | [optional] 
**minimumLauncherVersion** | **int** |  | [optional] 
**libraries** | [**OpenAPI\Server\Model\Library**](Library.md) |  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


