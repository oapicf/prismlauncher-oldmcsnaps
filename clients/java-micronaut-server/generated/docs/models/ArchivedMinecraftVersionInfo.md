

# ArchivedMinecraftVersionInfo

Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.

The class is defined in **[ArchivedMinecraftVersionInfo.java](../../src/main/java/org/openapitools/model/ArchivedMinecraftVersionInfo.java)**

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | `String` |  |  [optional property]
**type** | `String` |  |  [optional property]
**time** | `String` | Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional property]
**releaseTime** | `String` | Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string. |  [optional property]
**assets** | `String` |  |  [optional property]
**assetIndex** | `AssetIndex` |  |  [optional property]
**mainClass** | `String` |  |  [optional property]
**minecraftArguments** | `String` | Legacy launcher argument template used by older version JSON files. |  [optional property]
**minimumLauncherVersion** | `Integer` |  |  [optional property]
**libraries** | `List&lt;Library&gt;` |  |  [optional property]












