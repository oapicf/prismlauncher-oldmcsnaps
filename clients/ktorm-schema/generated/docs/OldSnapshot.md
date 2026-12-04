
# Table `OldSnapshot`
(mapped from: OldSnapshot)

## Properties
Name | Mapping | SQL Type | Default | Type | Description | Notes
---- | ------- | -------- | ------- | ---- | ----------- | -----
**id** | id | text NOT NULL PRIMARY KEY |  | **kotlin.String** | PrismLauncher&#39;s identifier for the Minecraft version. | 
**wiki** | wiki | text NOT NULL |  | [**java.net.URI**](java.net.URI.md) | Minecraft Wiki page for the version. | 
**url** | url | text NOT NULL |  | [**java.net.URI**](java.net.URI.md) | URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. | 
**sha1** | sha1 | text NOT NULL |  | **kotlin.String** | SHA-1 digest of the archived client JAR. | 
**propertySize** | size | long UNSIGNED NOT NULL |  | **kotlin.Long** | Size of the archived client JAR in bytes. | 
**jar** | jar | text NOT NULL |  | [**java.net.URI**](java.net.URI.md) | Direct URL of the archived Minecraft client JAR. | 








