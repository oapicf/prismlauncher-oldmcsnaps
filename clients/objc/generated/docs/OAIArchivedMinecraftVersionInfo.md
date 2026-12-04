# OAIArchivedMinecraftVersionInfo

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**_id** | **NSString*** |  | [optional] 
**type** | **NSString*** |  | [optional] 
**time** | **NSString*** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**releaseTime** | **NSString*** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**assets** | **NSString*** |  | [optional] 
**assetIndex** | [**OAIAssetIndex***](OAIAssetIndex.md) |  | [optional] 
**mainClass** | **NSString*** |  | [optional] 
**minecraftArguments** | **NSString*** | Legacy launcher argument template used by older version JSON files. | [optional] 
**minimumLauncherVersion** | **NSNumber*** |  | [optional] 
**libraries** | [**NSArray&lt;OAILibrary&gt;***](OAILibrary.md) |  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


