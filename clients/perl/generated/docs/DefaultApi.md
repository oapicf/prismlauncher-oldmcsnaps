# WWW::OpenAPIClient::DefaultApi

## Load the API package
```perl
use WWW::OpenAPIClient::Object::DefaultApi;
```

All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_archived_minecraft_version_info**](DefaultApi.md#get_archived_minecraft_version_info) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
[**get_old_minecraft_snapshots**](DefaultApi.md#get_old_minecraft_snapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


# **get_archived_minecraft_version_info**
> ArchivedMinecraftVersionInfo get_archived_minecraft_version_info(version_json_id => $version_json_id)

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example
```perl
use Data::Dumper;
use WWW::OpenAPIClient::DefaultApi;
my $api_instance = WWW::OpenAPIClient::DefaultApi->new(
);

my $version_json_id = b1.9-pre3; # string | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.

eval {
    my $result = $api_instance->get_archived_minecraft_version_info(version_json_id => $version_json_id);
    print Dumper($result);
};
if ($@) {
    warn "Exception when calling DefaultApi->get_archived_minecraft_version_info: $@\n";
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **version_json_id** | **string**| Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;. | 

### Return type

[**ArchivedMinecraftVersionInfo**](ArchivedMinecraftVersionInfo.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_old_minecraft_snapshots**
> OldSnapshotsManifest get_old_minecraft_snapshots()

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example
```perl
use Data::Dumper;
use WWW::OpenAPIClient::DefaultApi;
my $api_instance = WWW::OpenAPIClient::DefaultApi->new(
);


eval {
    my $result = $api_instance->get_old_minecraft_snapshots();
    print Dumper($result);
};
if ($@) {
    warn "Exception when calling DefaultApi->get_old_minecraft_snapshots: $@\n";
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

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

