
# AssetIndex

Reference to the Minecraft asset index used by the version.

## Properties

Name | Type
------------ | -------------
`id` | string
`sha1` | string
`size` | number
`totalSize` | number
`url` | string

## Example

```typescript
import type { AssetIndex } from ''

// TODO: Update the object below with actual values
const example = {
  "id": pre-1.6,
  "sha1": 4759bad2824e419da9db32861fcdc3a274336532,
  "size": 73813,
  "totalSize": 49381897,
  "url": https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json,
} satisfies AssetIndex

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as AssetIndex
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


