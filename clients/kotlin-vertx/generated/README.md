# org.openapitools - Kotlin Server library for PrismLauncher Old Minecraft Snapshots

## Requires

* Kotlin 1.3.10
* Maven 3.3

## Build

```
mvn clean package
```

This runs all tests and packages the library.

## Features/Implementation Notes

* Supports JSON inputs/outputs and Form inputs.
* Supports collection formats for query parameters: csv, tsv, ssv, pipes.
* Some Kotlin and Java types are fully qualified to avoid conflicts with types defined in OpenAPI definitions.

<a id="documentation-for-api-endpoints"></a>
## Documentation for API Endpoints

All URIs are relative to *https://raw.githubusercontent.com*

Class | Method | HTTP request | Description
------------ | ------------- | ------------- | -------------
*DefaultApi* | [**getArchivedMinecraftVersionInfo**](docs/DefaultApi.md#getarchivedminecraftversioninfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
*DefaultApi* | [**getOldMinecraftSnapshots**](docs/DefaultApi.md#getoldminecraftsnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


<a id="documentation-for-models"></a>
## Documentation for Models

 - [org.openapitools.server.api.model.ArchivedMinecraftVersionInfo](docs/ArchivedMinecraftVersionInfo.md)
 - [org.openapitools.server.api.model.AssetIndex](docs/AssetIndex.md)
 - [org.openapitools.server.api.model.Library](docs/Library.md)
 - [org.openapitools.server.api.model.OldSnapshot](docs/OldSnapshot.md)
 - [org.openapitools.server.api.model.OldSnapshotsManifest](docs/OldSnapshotsManifest.md)


<a id="documentation-for-authorization"></a>
## Documentation for Authorization

Endpoints do not require authorization.

