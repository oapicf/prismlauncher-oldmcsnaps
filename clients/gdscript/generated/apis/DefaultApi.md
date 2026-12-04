<a name="__pageTop"></a>
# DefaultApi   { #DefaultApi }


All URIs are relative to *https://raw.githubusercontent.com*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_archived_minecraft_version_info**](#get_archived_minecraft_version_info) | **GET** `/download/Minecraft-JSONs/{versionJsonId}.json` | Get archived Minecraft version info
[**get_old_minecraft_snapshots**](#get_old_minecraft_snapshots) | **GET** `/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json` | Get old Minecraft snapshots manifest

# **get_archived_minecraft_version_info**   { #get_archived_minecraft_version_info }
<a name="get_archived_minecraft_version_info"></a>

> `get_archived_minecraft_version_info(versionJsonId: String, on_success: Callable, on_failure: Callable)`

Get archived Minecraft version info

Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.

### Example


```gdscript

# Customize configuration
var config := ApiConfig.new()
config.host = "localhost"
config.port = 8080
#config.tls_enabled = true
#config.trusted_chain = preload("res://my_cert_chain.crt")

# Instantiate the api
var api = DefaultApi.new(config)
# You can also provide your own HTTPClient, to re-use it across apis.
#var api = DefaultApi.new(config, client)


# Invoke an endpoint
api.get_archived_minecraft_version_info(
	# versionJsonId: String   Eg: b1.9-pre3
	# Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
	versionJsonId,
	# On Success
	func(response):  # response is ApiResponse
		prints("Success!", "get_archived_minecraft_version_info", response)
		assert(response.data is ArchivedMinecraftVersionInfo)
		pass  # do things, make stuff
		,
	# On Error
	func(error):  # error is ApiError
		push_error(str(error))
		,
)

```

# **get_old_minecraft_snapshots**   { #get_old_minecraft_snapshots }
<a name="get_old_minecraft_snapshots"></a>

> `get_old_minecraft_snapshots( on_success: Callable, on_failure: Callable)`

Get old Minecraft snapshots manifest

Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.

### Example


```gdscript

# Customize configuration
var config := ApiConfig.new()
config.host = "localhost"
config.port = 8080
#config.tls_enabled = true
#config.trusted_chain = preload("res://my_cert_chain.crt")

# Instantiate the api
var api = DefaultApi.new(config)
# You can also provide your own HTTPClient, to re-use it across apis.
#var api = DefaultApi.new(config, client)


# Invoke an endpoint
api.get_old_minecraft_snapshots(
	# On Success
	func(response):  # response is ApiResponse
		prints("Success!", "get_old_minecraft_snapshots", response)
		assert(response.data is OldSnapshotsManifest)
		pass  # do things, make stuff
		,
	# On Error
	func(error):  # error is ApiError
		push_error(str(error))
		,
)

```


### Authorization

No authorization required.

[[Back to top]](#__pageTop) \
[[Back to API list]](../README.md#documentation-for-api-endpoints) \
[[Back to Model list]](../README.md#documentation-for-models) \
[[Back to README]](../README.md) \

