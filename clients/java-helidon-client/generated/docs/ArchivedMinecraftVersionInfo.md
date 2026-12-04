

# ArchivedMinecraftVersionInfo

Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**type** | **String** |  |  [optional] |
|**time** | **String** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional] |
|**releaseTime** | **String** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional] |
|**assets** | **String** |  |  [optional] |
|**assetIndex** | **AssetIndex** |  |  [optional] |
|**mainClass** | **String** |  |  [optional] |
|**minecraftArguments** | **String** | Legacy launcher argument template used by older version JSON files. |  [optional] |
|**minimumLauncherVersion** | **Integer** |  |  [optional] |
|**libraries** | **List&lt;Library&gt;** |  |  [optional] |



