# ArchivedMinecraftVersionInfo
## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id** | **String** |  | [optional] 
**Type** | **String** |  | [optional] 
**Time** | **String** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**ReleaseTime** | **String** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**Assets** | **String** |  | [optional] 
**AssetIndex** | [**AssetIndex**](AssetIndex.md) |  | [optional] 
**MainClass** | **String** |  | [optional] 
**MinecraftArguments** | **String** | Legacy launcher argument template used by older version JSON files. | [optional] 
**MinimumLauncherVersion** | **Int32** |  | [optional] 
**Libraries** | [**Library[]**](Library.md) |  | [optional] 

## Examples

- Prepare the resource
```powershell
$ArchivedMinecraftVersionInfo = Initialize-PSOpenAPIToolsArchivedMinecraftVersionInfo  -Id b1.9-pre3 `
 -Type snapshot `
 -Time 2011-10-06 `
 -ReleaseTime 2011-10-06 `
 -Assets pre-1.6 `
 -AssetIndex null `
 -MainClass net.minecraft.launchwrapper.Launch `
 -MinecraftArguments null `
 -MinimumLauncherVersion 4 `
 -Libraries null
```

- Convert the resource to JSON
```powershell
$ArchivedMinecraftVersionInfo | ConvertTo-JSON
```

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

