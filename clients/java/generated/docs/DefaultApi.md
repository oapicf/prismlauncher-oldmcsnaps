# DefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getArchivedMinecraftVersionInfo**](DefaultApi.md#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info |
| [**getOldMinecraftSnapshots**](DefaultApi.md#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest |


<a id="getArchivedMinecraftVersionInfo"></a>
# **getArchivedMinecraftVersionInfo**
> ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(versionJsonId)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.

### Example
```java
// Import classes:
import com.github.oapicf.prismlauncheroldmcsnaps.ApiClient;
import com.github.oapicf.prismlauncheroldmcsnaps.ApiException;
import com.github.oapicf.prismlauncheroldmcsnaps.Configuration;
import com.github.oapicf.prismlauncheroldmcsnaps.models.*;
import com.github.oapicf.prismlauncheroldmcsnaps.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://raw.githubusercontent.com");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    String versionJsonId = "b1.9-pre3"; // String | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
    try {
      ArchivedMinecraftVersionInfo result = apiInstance.getArchivedMinecraftVersionInfo(versionJsonId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#getArchivedMinecraftVersionInfo");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **versionJsonId** | **String**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | |

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Archived Minecraft version metadata |  -  |
| **404** | Archived version JSON not found |  -  |

<a id="getOldMinecraftSnapshots"></a>
# **getOldMinecraftSnapshots**
> OldSnapshotsManifest getOldMinecraftSnapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example
```java
// Import classes:
import com.github.oapicf.prismlauncheroldmcsnaps.ApiClient;
import com.github.oapicf.prismlauncheroldmcsnaps.ApiException;
import com.github.oapicf.prismlauncheroldmcsnaps.Configuration;
import com.github.oapicf.prismlauncheroldmcsnaps.models.*;
import com.github.oapicf.prismlauncheroldmcsnaps.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://raw.githubusercontent.com");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    try {
      OldSnapshotsManifest result = apiInstance.getOldMinecraftSnapshots();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#getOldMinecraftSnapshots");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OldSnapshotsManifest**](OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Old Minecraft snapshots manifest |  -  |

