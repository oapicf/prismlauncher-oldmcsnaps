# AssetIndex
## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id** | **String** |  | [optional] 
**Sha1** | **String** |  | [optional] 
**Size** | **Int64** |  | [optional] 
**TotalSize** | **Int64** |  | [optional] 
**Url** | **String** |  | [optional] 

## Examples

- Prepare the resource
```powershell
$AssetIndex = Initialize-PSOpenAPIToolsAssetIndex  -Id pre-1.6 `
 -Sha1 4759bad2824e419da9db32861fcdc3a274336532 `
 -Size 73813 `
 -TotalSize 49381897 `
 -Url https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json
```

- Convert the resource to JSON
```powershell
$AssetIndex | ConvertTo-JSON
```

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

