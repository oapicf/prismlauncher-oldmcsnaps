# openapi::OldSnapshot


## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **character** | PrismLauncher&#39;s identifier for the Minecraft version. | 
**wiki** | **character** | Minecraft Wiki page for the version. | 
**url** | **character** | URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. | 
**sha1** | **character** | SHA-1 digest of the archived client JAR. | [Pattern: ^[0-9a-fA-F]{40}$] 
**size** | **integer** | Size of the archived client JAR in bytes. | [Min: 0] 
**jar** | **character** | Direct URL of the archived Minecraft client JAR. | 


