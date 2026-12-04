# ArchivedMinecraftVersionInfo

Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **string** |  | [optional] [default to undefined]
**type** | **string** |  | [optional] [default to undefined]
**time** | **string** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to undefined]
**releaseTime** | **string** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] [default to undefined]
**assets** | **string** |  | [optional] [default to undefined]
**assetIndex** | [**AssetIndex**](AssetIndex.md) |  | [optional] [default to undefined]
**mainClass** | **string** |  | [optional] [default to undefined]
**minecraftArguments** | **string** | Legacy launcher argument template used by older version JSON files. | [optional] [default to undefined]
**minimumLauncherVersion** | **number** |  | [optional] [default to undefined]
**libraries** | [**Array&lt;Library&gt;**](Library.md) |  | [optional] [default to undefined]

## Example

```typescript
import { ArchivedMinecraftVersionInfo } from './api';

const instance: ArchivedMinecraftVersionInfo = {
    id,
    type,
    time,
    releaseTime,
    assets,
    assetIndex,
    mainClass,
    minecraftArguments,
    minimumLauncherVersion,
    libraries,
};
```

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)
