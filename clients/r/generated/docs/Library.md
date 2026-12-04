# openapi::Library

Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **character** | Maven-style coordinate of the library. | [optional] 
**downloads** | [**map(AnyType)**](AnyType.md) |  | [optional] 
**natives** | **map(character)** |  | [optional] 
**extract** | [**map(AnyType)**](AnyType.md) |  | [optional] 
**rules** | [**array[map(AnyType)]**](map.md) |  | [optional] 


