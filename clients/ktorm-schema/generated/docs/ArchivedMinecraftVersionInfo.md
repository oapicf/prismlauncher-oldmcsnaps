
# Table `ArchivedMinecraftVersionInfo`
(mapped from: ArchivedMinecraftVersionInfo)

## Properties
Name | Mapping | SQL Type | Default | Type | Description | Notes
---- | ------- | -------- | ------- | ---- | ----------- | -----
**id** | id | text PRIMARY KEY |  | **kotlin.String** |  |  [optional]
**type** | type | text |  | **kotlin.String** |  |  [optional]
**time** | time | text |  | **kotlin.String** | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional]
**releaseTime** | releaseTime | text |  | **kotlin.String** | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional]
**assets** | assets | text |  | **kotlin.String** |  |  [optional]
**assetIndex** | assetIndex | long |  | [**AssetIndex**](AssetIndex.md) |  |  [optional] [foreignkey]
**mainClass** | mainClass | text |  | **kotlin.String** |  |  [optional]
**minecraftArguments** | minecraftArguments | text |  | **kotlin.String** | Legacy launcher argument template used by older version JSON files. |  [optional]
**minimumLauncherVersion** | minimumLauncherVersion | int |  | **kotlin.Int** |  |  [optional]
**libraries** | `One-To-Many` | `----` | `----`  | [**kotlin.Array&lt;Library&gt;**](Library.md) |  |  [optional]











# **Table `ArchivedMinecraftVersionInfoLibrary`**
(mapped from: ArchivedMinecraftVersionInfoLibrary)

## Properties
Name | Mapping | SQL Type | Default | Type | Description | Notes
---- | ------- | -------- | ------- | ---- | ----------- | -----
archivedMinecraftVersionInfo | archivedMinecraftVersionInfo | long | | kotlin.Long | Primary Key | *one*
library | library | long | | kotlin.Long | Foreign Key | *many*



