# OpenAPI\Server\Api\DefaultApiInterface

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getArchivedMinecraftVersionInfo**](DefaultApiInterface.md#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**getOldMinecraftSnapshots**](DefaultApiInterface.md#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


## Service Declaration
```yaml
# config/services.yaml
services:
    # ...
    Acme\MyBundle\Api\DefaultApi:
        tags:
            - { name: "open_api_server.api", api: "default" }
    # ...
```

## **getArchivedMinecraftVersionInfo**
> OpenAPI\Server\Model\ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo($versionJsonId)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example Implementation
```php
<?php
// src/Acme/MyBundle/Api/DefaultApiInterface.php

namespace Acme\MyBundle\Api;

use OpenAPI\Server\Api\DefaultApiInterface;

class DefaultApi implements DefaultApiInterface
{

    // ...

    /**
     * Implementation of DefaultApiInterface#getArchivedMinecraftVersionInfo
     */
    public function getArchivedMinecraftVersionInfo(string $versionJsonId, int &$responseCode, array &$responseHeaders): array|object|null
    {
        // Implement the operation ...
    }

    // ...
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **versionJsonId** | **string**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. |

### Return type

[**OpenAPI\Server\Model\ArchivedMinecraftVersionInfo**](../Model/ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

## **getOldMinecraftSnapshots**
> OpenAPI\Server\Model\OldSnapshotsManifest getOldMinecraftSnapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example Implementation
```php
<?php
// src/Acme/MyBundle/Api/DefaultApiInterface.php

namespace Acme\MyBundle\Api;

use OpenAPI\Server\Api\DefaultApiInterface;

class DefaultApi implements DefaultApiInterface
{

    // ...

    /**
     * Implementation of DefaultApiInterface#getOldMinecraftSnapshots
     */
    public function getOldMinecraftSnapshots(int &$responseCode, array &$responseHeaders): array|object|null
    {
        // Implement the operation ...
    }

    // ...
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OpenAPI\Server\Model\OldSnapshotsManifest**](../Model/OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../../README.md#documentation-for-api-endpoints) [[Back to Model list]](../../README.md#documentation-for-models) [[Back to README]](../../README.md)

