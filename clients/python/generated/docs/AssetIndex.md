# AssetIndex

Reference to the Minecraft asset index used by the version.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**sha1** | **str** |  | [optional] 
**size** | **int** |  | [optional] 
**total_size** | **int** |  | [optional] 
**url** | **str** |  | [optional] 

## Example

```python
from prismlauncheroldmcsnaps.models.asset_index import AssetIndex

# TODO update the JSON string below
json = "{}"
# create an instance of AssetIndex from a JSON string
asset_index_instance = AssetIndex.from_json(json)
# print the JSON string representation of the object
print(AssetIndex.to_json())

# convert the object into a dict
asset_index_dict = asset_index_instance.to_dict()
# create an instance of AssetIndex from a dict
asset_index_from_dict = AssetIndex.from_dict(asset_index_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


