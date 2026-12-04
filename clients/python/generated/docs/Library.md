# Library

Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **str** | Maven-style coordinate of the library. | [optional] 
**downloads** | **Dict[str, object]** |  | [optional] 
**natives** | **Dict[str, str]** |  | [optional] 
**extract** | **Dict[str, object]** |  | [optional] 
**rules** | **List[Dict[str, object]]** |  | [optional] 

## Example

```python
from prismlauncheroldmcsnaps.models.library import Library

# TODO update the JSON string below
json = "{}"
# create an instance of Library from a JSON string
library_instance = Library.from_json(json)
# print the JSON string representation of the object
print(Library.to_json())

# convert the object into a dict
library_dict = library_instance.to_dict()
# create an instance of Library from a dict
library_from_dict = Library.from_dict(library_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


