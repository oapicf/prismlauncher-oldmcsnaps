# DefaultController

All URIs are relative to `""`

The controller class is defined in **[DefaultController.java](../../src/main/java/org/openapitools/controller/DefaultController.java)**

Method | HTTP request | Description
------------- | ------------- | -------------
[**getArchivedMinecraftVersionInfo**](#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**getOldMinecraftSnapshots**](#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest

<a id="getArchivedMinecraftVersionInfo"></a>
# **getArchivedMinecraftVersionInfo**
```java
Mono<ArchivedMinecraftVersionInfo> DefaultController.getArchivedMinecraftVersionInfo(versionJsonId)
```

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.

### Parameters
Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
**versionJsonId** | `String` | Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. |

### Return type
[**ArchivedMinecraftVersionInfo**](../../docs/models/ArchivedMinecraftVersionInfo.md)


### HTTP request headers
 - **Accepts Content-Type**: Not defined
 - **Produces Content-Type**: `application/json`

<a id="getOldMinecraftSnapshots"></a>
# **getOldMinecraftSnapshots**
```java
Mono<OldSnapshotsManifest> DefaultController.getOldMinecraftSnapshots()
```

Get old Minecraft snapshots manifest

Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.


### Return type
[**OldSnapshotsManifest**](../../docs/models/OldSnapshotsManifest.md)


### HTTP request headers
 - **Accepts Content-Type**: Not defined
 - **Produces Content-Type**: `application/json`

