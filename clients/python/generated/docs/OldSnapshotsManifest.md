# OldSnapshotsManifest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**old_snapshots** | [**List[OldSnapshot]**](OldSnapshot.md) |  | 

## Example

```python
from prismlauncheroldmcsnaps.models.old_snapshots_manifest import OldSnapshotsManifest

# TODO update the JSON string below
json = "{}"
# create an instance of OldSnapshotsManifest from a JSON string
old_snapshots_manifest_instance = OldSnapshotsManifest.from_json(json)
# print the JSON string representation of the object
print(OldSnapshotsManifest.to_json())

# convert the object into a dict
old_snapshots_manifest_dict = old_snapshots_manifest_instance.to_dict()
# create an instance of OldSnapshotsManifest from a dict
old_snapshots_manifest_from_dict = OldSnapshotsManifest.from_dict(old_snapshots_manifest_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


