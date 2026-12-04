# Library

Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **string** | Maven-style coordinate of the library. | [optional] [default to undefined]
**downloads** | **{ [key: string]: any; }** |  | [optional] [default to undefined]
**natives** | **{ [key: string]: string; }** |  | [optional] [default to undefined]
**extract** | **{ [key: string]: any; }** |  | [optional] [default to undefined]
**rules** | **Array&lt;{ [key: string]: any; }&gt;** |  | [optional] [default to undefined]

## Example

```typescript
import { Library } from './api';

const instance: Library = {
    name,
    downloads,
    natives,
    extract,
    rules,
};
```

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)
