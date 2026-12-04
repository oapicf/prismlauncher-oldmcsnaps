
# OldSnapshot


## Properties

Name | Type
------------ | -------------
`id` | string
`wiki` | string
`url` | string
`sha1` | string
`size` | number
`jar` | string

## Example

```typescript
import type { OldSnapshot } from ''

// TODO: Update the object below with actual values
const example = {
  "id": b1_9-pre3,
  "wiki": https://minecraft.wiki/w/Java_Edition_b1.9-pre3,
  "url": https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json,
  "sha1": 5b7fe76a602b7511c97740e36dc25040ccb6e76b,
  "size": 2087104,
  "jar": https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar,
} satisfies OldSnapshot

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as OldSnapshot
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


