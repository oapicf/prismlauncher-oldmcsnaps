# OldSnapshot


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **string** | PrismLauncher\&#39;s identifier for the Minecraft version. | [default to undefined]
**wiki** | **string** | Minecraft Wiki page for the version. | [default to undefined]
**url** | **string** | URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. | [default to undefined]
**sha1** | **string** | SHA-1 digest of the archived client JAR. | [default to undefined]
**size** | **number** | Size of the archived client JAR in bytes. | [default to undefined]
**jar** | **string** | Direct URL of the archived Minecraft client JAR. | [default to undefined]

## Example

```typescript
import { OldSnapshot } from './api';

const instance: OldSnapshot = {
    id,
    wiki,
    url,
    sha1,
    size,
    jar,
};
```

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)
