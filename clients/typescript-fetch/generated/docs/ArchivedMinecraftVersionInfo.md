
# ArchivedMinecraftVersionInfo

Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.

## Properties

Name | Type
------------ | -------------
`id` | string
`type` | string
`time` | string
`releaseTime` | string
`assets` | string
`assetIndex` | [AssetIndex](AssetIndex.md)
`mainClass` | string
`minecraftArguments` | string
`minimumLauncherVersion` | number
`libraries` | [Array&lt;Library&gt;](Library.md)

## Example

```typescript
import type { ArchivedMinecraftVersionInfo } from ''

// TODO: Update the object below with actual values
const example = {
  "id": b1.9-pre3,
  "type": snapshot,
  "time": 2011-10-06,
  "releaseTime": 2011-10-06,
  "assets": pre-1.6,
  "assetIndex": null,
  "mainClass": net.minecraft.launchwrapper.Launch,
  "minecraftArguments": null,
  "minimumLauncherVersion": 4,
  "libraries": null,
} satisfies ArchivedMinecraftVersionInfo

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as ArchivedMinecraftVersionInfo
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


