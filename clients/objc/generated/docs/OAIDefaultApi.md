# OAIDefaultApi

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getArchivedMinecraftVersionInfo**](OAIDefaultApi.md#getarchivedminecraftversioninfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**getOldMinecraftSnapshots**](OAIDefaultApi.md#getoldminecraftsnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


# **getArchivedMinecraftVersionInfo**
```objc
-(NSURLSessionTask*) getArchivedMinecraftVersionInfoWithVersionJsonId: (NSString*) versionJsonId
        completionHandler: (void (^)(OAIArchivedMinecraftVersionInfo* output, NSError* error)) handler;
```

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example
```objc

NSString* versionJsonId = b1.9-pre3; // Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.

OAIDefaultApi*apiInstance = [[OAIDefaultApi alloc] init];

// Get archived Minecraft version info
[apiInstance getArchivedMinecraftVersionInfoWithVersionJsonId:versionJsonId
          completionHandler: ^(OAIArchivedMinecraftVersionInfo* output, NSError* error) {
                        if (output) {
                            NSLog(@"%@", output);
                        }
                        if (error) {
                            NSLog(@"Error calling OAIDefaultApi->getArchivedMinecraftVersionInfo: %@", error);
                        }
                    }];
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **versionJsonId** | **NSString***| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | 

### Return type

[**OAIArchivedMinecraftVersionInfo***](OAIArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **getOldMinecraftSnapshots**
```objc
-(NSURLSessionTask*) getOldMinecraftSnapshotsWithCompletionHandler: 
        (void (^)(OAIOldSnapshotsManifest* output, NSError* error)) handler;
```

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example
```objc


OAIDefaultApi*apiInstance = [[OAIDefaultApi alloc] init];

// Get old Minecraft snapshots manifest
[apiInstance getOldMinecraftSnapshotsWithCompletionHandler: 
          ^(OAIOldSnapshotsManifest* output, NSError* error) {
                        if (output) {
                            NSLog(@"%@", output);
                        }
                        if (error) {
                            NSLog(@"Error calling OAIDefaultApi->getOldMinecraftSnapshots: %@", error);
                        }
                    }];
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**OAIOldSnapshotsManifest***](OAIOldSnapshotsManifest.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

