# ArchivedMinecraftVersionInfo

Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**type** | **str** |  | [optional] 
**time** | **str** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**release_time** | **str** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. | [optional] 
**assets** | **str** |  | [optional] 
**asset_index** | [**AssetIndex**](AssetIndex.md) |  | [optional] 
**main_class** | **str** |  | [optional] 
**minecraft_arguments** | **str** | Legacy launcher argument template used by older version JSON files. | [optional] 
**minimum_launcher_version** | **int** |  | [optional] 
**libraries** | [**List[Library]**](Library.md) |  | [optional] 

## Example

```python
from prismlauncheroldmcsnaps.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo

# TODO update the JSON string below
json = "{}"
# create an instance of ArchivedMinecraftVersionInfo from a JSON string
archived_minecraft_version_info_instance = ArchivedMinecraftVersionInfo.from_json(json)
# print the JSON string representation of the object
print(ArchivedMinecraftVersionInfo.to_json())

# convert the object into a dict
archived_minecraft_version_info_dict = archived_minecraft_version_info_instance.to_dict()
# create an instance of ArchivedMinecraftVersionInfo from a dict
archived_minecraft_version_info_from_dict = ArchivedMinecraftVersionInfo.from_dict(archived_minecraft_version_info_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


