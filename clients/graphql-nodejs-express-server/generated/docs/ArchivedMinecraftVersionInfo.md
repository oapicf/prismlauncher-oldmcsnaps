# ArchivedMinecraftVersionInfo

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id_** | **String!** |  | [optional] [default to null]
**Type_** | **String!** |  | [optional] [default to null]
**time** | **String!** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to null]
**releaseTime** | **String!** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to null]
**assets** | **String!** |  | [optional] [default to null]
**assetIndex** | [***AssetIndex**](AssetIndex.md) |  | [optional] [default to null]
**mainClass** | **String!** |  | [optional] [default to null]
**minecraftArguments** | **String!** | Legacy launcher argument template used by older version JSON files. | [optional] [default to null]
**minimumLauncherVersion** | **Int!** |  | [optional] [default to null]
**libraries** | [**Library**](Library.md) |  | [optional] [default to null]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


