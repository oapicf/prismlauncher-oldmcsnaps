# openapi::ArchivedMinecraftVersionInfo

Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **character** |  | [optional] 
**type** | **character** |  | [optional] 
**time** | **character** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**releaseTime** | **character** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**assets** | **character** |  | [optional] 
**assetIndex** | [**AssetIndex**](AssetIndex.md) |  | [optional] 
**mainClass** | **character** |  | [optional] 
**minecraftArguments** | **character** | Legacy launcher argument template used by older version JSON files. | [optional] 
**minimumLauncherVersion** | **integer** |  | [optional] 
**libraries** | [**array[Library]**](Library.md) |  | [optional] 


