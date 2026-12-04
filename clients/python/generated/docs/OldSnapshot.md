# OldSnapshot


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** | PrismLauncher&#39;s identifier for the Minecraft version. | 
**wiki** | **str** | Minecraft Wiki page for the version. | 
**url** | **str** | URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. | 
**sha1** | **str** | SHA-1 digest of the archived client JAR. | 
**size** | **int** | Size of the archived client JAR in bytes. | 
**jar** | **str** | Direct URL of the archived Minecraft client JAR. | 

## Example

```python
from prismlauncheroldmcsnaps.models.old_snapshot import OldSnapshot

# TODO update the JSON string below
json = "{}"
# create an instance of OldSnapshot from a JSON string
old_snapshot_instance = OldSnapshot.from_json(json)
# print the JSON string representation of the object
print(OldSnapshot.to_json())

# convert the object into a dict
old_snapshot_dict = old_snapshot_instance.to_dict()
# create an instance of OldSnapshot from a dict
old_snapshot_from_dict = OldSnapshot.from_dict(old_snapshot_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


