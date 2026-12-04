# Library
## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Name** | **String** | Maven-style coordinate of the library. | [optional] 
**Downloads** | [**System.Collections.Hashtable**](AnyType.md) |  | [optional] 
**Natives** | **System.Collections.Hashtable** |  | [optional] 
**Extract** | [**System.Collections.Hashtable**](AnyType.md) |  | [optional] 
**Rules** | [**System.Collections.Hashtable[]**](Map.md) |  | [optional] 

## Examples

- Prepare the resource
```powershell
$Library = Initialize-PSOpenAPIToolsLibrary  -Name net.minecraft:launchwrapper:1.5 `
 -Downloads null `
 -Natives null `
 -Extract null `
 -Rules null
```

- Convert the resource to JSON
```powershell
$Library | ConvertTo-JSON
```

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

