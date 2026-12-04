
# Library

Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.

## Properties

Name | Type
------------ | -------------
`name` | string
`downloads` | { [key: string]: any; }
`natives` | { [key: string]: string; }
`extract` | { [key: string]: any; }
`rules` | Array&lt;{ [key: string]: any; }&gt;

## Example

```typescript
import type { Library } from ''

// TODO: Update the object below with actual values
const example = {
  "name": net.minecraft:launchwrapper:1.5,
  "downloads": null,
  "natives": null,
  "extract": null,
  "rules": null,
} satisfies Library

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as Library
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


