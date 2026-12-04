# Org.OpenAPITools.Model.ArchivedMinecraftVersionInfo
Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id** | **string** |  | [optional] 
**Type** | **string** |  | [optional] 
**Time** | **string** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**ReleaseTime** | **string** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**Assets** | **string** |  | [optional] 
**AssetIndex** | [**AssetIndex**](AssetIndex.md) |  | [optional] 
**MainClass** | **string** |  | [optional] 
**MinecraftArguments** | **string** | Legacy launcher argument template used by older version JSON files. | [optional] 
**MinimumLauncherVersion** | **int** |  | [optional] 
**Libraries** | [**List&lt;Library&gt;**](Library.md) |  | [optional] 

[[Back to Model list]](../../README.md#documentation-for-models) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to README]](../../README.md)

