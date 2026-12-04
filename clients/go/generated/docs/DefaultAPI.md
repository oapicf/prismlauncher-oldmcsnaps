# \DefaultAPI

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**GetArchivedMinecraftVersionInfo**](DefaultAPI.md#GetArchivedMinecraftVersionInfo) | **Get** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**GetOldMinecraftSnapshots**](DefaultAPI.md#GetOldMinecraftSnapshots) | **Get** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest



## GetArchivedMinecraftVersionInfo

> ArchivedMinecraftVersionInfo GetArchivedMinecraftVersionInfo(ctx, versionJsonId).Execute()

Get archived Minecraft version info



### Example

```go
package main

import (
	"context"
	"fmt"
	"os"
	openapiclient "github.com/oapicf/prismlauncher-oldmcsnaps"
)

func main() {
	versionJsonId := "b1.9-pre3" // string | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.

	configuration := openapiclient.NewConfiguration()
	apiClient := openapiclient.NewAPIClient(configuration)
	resp, r, err := apiClient.DefaultAPI.GetArchivedMinecraftVersionInfo(context.Background(), versionJsonId).Execute()
	if err != nil {
		fmt.Fprintf(os.Stderr, "Error when calling `DefaultAPI.GetArchivedMinecraftVersionInfo``: %v\n", err)
		fmt.Fprintf(os.Stderr, "Full HTTP response: %v\n", r)
	}
	// response from `GetArchivedMinecraftVersionInfo`: ArchivedMinecraftVersionInfo
	fmt.Fprintf(os.Stdout, "Response from `DefaultAPI.GetArchivedMinecraftVersionInfo`: %v\n", resp)
}
```

### Path Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
**ctx** | **context.Context** | context for authentication, logging, cancellation, deadlines, tracing, etc.
**versionJsonId** | **string** | Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | 

### Other Parameters

Other parameters are passed through a pointer to a apiGetArchivedMinecraftVersionInfoRequest struct via the builder pattern


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------


### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints)
[[Back to Model list]](../README.md#documentation-for-models)
[[Back to README]](../README.md)


## GetOldMinecraftSnapshots

> OldSnapshotsManifest GetOldMinecraftSnapshots(ctx).Execute()

Get old Minecraft snapshots manifest



### Example

```go
package main

import (
	"context"
	"fmt"
	"os"
	openapiclient "github.com/oapicf/prismlauncher-oldmcsnaps"
)

func main() {

	configuration := openapiclient.NewConfiguration()
	apiClient := openapiclient.NewAPIClient(configuration)
	resp, r, err := apiClient.DefaultAPI.GetOldMinecraftSnapshots(context.Background()).Execute()
	if err != nil {
		fmt.Fprintf(os.Stderr, "Error when calling `DefaultAPI.GetOldMinecraftSnapshots``: %v\n", err)
		fmt.Fprintf(os.Stderr, "Full HTTP response: %v\n", r)
	}
	// response from `GetOldMinecraftSnapshots`: OldSnapshotsManifest
	fmt.Fprintf(os.Stdout, "Response from `DefaultAPI.GetOldMinecraftSnapshots`: %v\n", resp)
}
```

### Path Parameters

This endpoint does not need any parameter.

### Other Parameters

Other parameters are passed through a pointer to a apiGetOldMinecraftSnapshotsRequest struct via the builder pattern


### Return type

[**OldSnapshotsManifest**](OldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints)
[[Back to Model list]](../README.md#documentation-for-models)
[[Back to README]](../README.md)

