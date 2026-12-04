# PSOpenAPITools.PSOpenAPITools\Api.DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**Get-ArchivedMinecraftVersionInfo**](DefaultApi.md#Get-ArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**Get-OldMinecraftSnapshots**](DefaultApi.md#Get-OldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


<a id="Get-ArchivedMinecraftVersionInfo"></a>
# **Get-ArchivedMinecraftVersionInfo**
> ArchivedMinecraftVersionInfo Get-ArchivedMinecraftVersionInfo<br>
> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[-VersionJsonId] <String><br>

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example
```powershell
$VersionJsonId = "b1.9-pre3" # String | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.

# Get archived Minecraft version info
try {
    $Result = Get-ArchivedMinecraftVersionInfo -VersionJsonId $VersionJsonId
} catch {
    Write-Host ("Exception occurred when calling Get-ArchivedMinecraftVersionInfo: {0}" -f ($_.ErrorDetails | ConvertFrom-Json))
    Write-Host ("Response headers: {0}" -f ($_.Exception.Response.Headers | ConvertTo-Json))
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **VersionJsonId** | **String**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | 

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md) (PSCustomObject)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

<a id="Get-OldMinecraftSnapshots"></a>
# **Get-OldMinecraftSnapshots**
> OldSnapshotsManifest Get-OldMinecraftSnapshots<br>

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example
```powershell

# Get old Minecraft snapshots manifest
try {
    $Result = Get-OldMinecraftSnapshots
} catch {
    Write-Host ("Exception occurred when calling Get-OldMinecraftSnapshots: {0}" -f ($_.ErrorDetails | ConvertFrom-Json))
    Write-Host ("Response headers: {0}" -f ($_.Exception.Response.Headers | ConvertTo-Json))
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OldSnapshotsManifest**](OldSnapshotsManifest.md) (PSCustomObject)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

