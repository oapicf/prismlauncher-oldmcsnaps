# DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getArchivedMinecraftVersionInfo**](DefaultApi.md#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info |
| [**getOldMinecraftSnapshots**](DefaultApi.md#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest |


## Creating DefaultApi

To initiate an instance of `DefaultApi`, you can use micronaut's `ApplicationContext`:
```java
/* imports
import io.micronaut.runtime.Micronaut;
import io.micronaut.context.ApplicationContext;
import org.openapitools.api.DefaultApi;
*/

ApplicationContext context = Micronaut.run(/* ... */);
PetApi apiInstance = context.getBean(DefaultApi.class);
```

Or the `@Inject` annotation:
```java
@Singleton
class MyClass {
    @Inject
    DefaultApi defaultApi;

    /* ... use the injected variable */
}
```
Note that the class needs to be annotated with one of Micronaut's [scope annotations](https://docs.micronaut.io/latest/guide/#scopes) like `Singleton` in order to be processed.

More information can be found inside [Inversion of Control guide section](https://docs.micronaut.io/latest/guide/#ioc).

<a id="getArchivedMinecraftVersionInfo"></a>
# **getArchivedMinecraftVersionInfo**
```java
Mono<ArchivedMinecraftVersionInfo> DefaultApi.getArchivedMinecraftVersionInfo(versionJsonId)
```

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.

### Parameters
| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **versionJsonId** | `String`| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | |


### Return type
[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)



### HTTP request headers
 - **Content-Type**: Not defined
 - **Accept**: `application/json`

<a id="getOldMinecraftSnapshots"></a>
# **getOldMinecraftSnapshots**
```java
Mono<OldSnapshotsManifest> DefaultApi.getOldMinecraftSnapshots()
```

Get old Minecraft snapshots manifest

Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.



### Return type
[**OldSnapshotsManifest**](OldSnapshotsManifest.md)



### HTTP request headers
 - **Content-Type**: Not defined
 - **Accept**: `application/json`

