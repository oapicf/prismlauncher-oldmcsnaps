# OldSnapshot
## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id** | **String** | PrismLauncher&#39;s identifier for the Minecraft version. | 
**Wiki** | **String** | Minecraft Wiki page for the version. | 
**Url** | **String** | URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. | 
**Sha1** | **String** | SHA-1 digest of the archived client JAR. | 
**Size** | **Int64** | Size of the archived client JAR in bytes. | 
**Jar** | **String** | Direct URL of the archived Minecraft client JAR. | 

## Examples

- Prepare the resource
```powershell
$OldSnapshot = Initialize-PSOpenAPIToolsOldSnapshot  -Id b1_9-pre3 `
 -Wiki https://minecraft.wiki/w/Java_Edition_b1.9-pre3 `
 -Url https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json `
 -Sha1 5b7fe76a602b7511c97740e36dc25040ccb6e76b `
 -Size 2087104 `
 -Jar https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar
```

- Convert the resource to JSON
```powershell
$OldSnapshot | ConvertTo-JSON
```

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

