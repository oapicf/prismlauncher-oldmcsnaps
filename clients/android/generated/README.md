# openapi-android-client

## Requirements

Building the API client library requires [Maven](https://maven.apache.org/) to be installed.

## Installation

To install the API client library to your local Maven repository, simply execute:

```shell
mvn install
```

To deploy it to a remote Maven repository instead, configure the settings of the repository and execute:

```shell
mvn deploy
```

Refer to the [official documentation](https://maven.apache.org/plugins/maven-deploy-plugin/usage.html) for more information.

### Maven users

Add this dependency to your project's POM:

```xml
<dependency>
    <groupId>org.openapitools</groupId>
    <artifactId>openapi-android-client</artifactId>
    <version>1.0.0</version>
    <scope>compile</scope>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
compile "org.openapitools:openapi-android-client:1.0.0"
```

### Others

At first generate the JAR by executing:

    mvn package

Then manually install the following JARs:

- target/openapi-android-client-1.0.0.jar
- target/lib/*.jar

## Getting Started

Please follow the [installation](#installation) instruction and execute the following Java code:

```java

import org.openapitools.client.api.DefaultApi;

public class DefaultApiExample {

    public static void main(String[] args) {
        DefaultApi apiInstance = new DefaultApi();
        String versionJsonId = b1.9-pre3; // String | Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
        try {
            ArchivedMinecraftVersionInfo result = apiInstance.getArchivedMinecraftVersionInfo(versionJsonId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#getArchivedMinecraftVersionInfo");
            e.printStackTrace();
        }
    }
}

```

## Documentation for API Endpoints

All URIs are relative to *https://raw.githubusercontent.com*

Class | Method | HTTP request | Description
------------ | ------------- | ------------- | -------------
*DefaultApi* | [**getArchivedMinecraftVersionInfo**](docs/DefaultApi.md#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
*DefaultApi* | [**getOldMinecraftSnapshots**](docs/DefaultApi.md#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


## Documentation for Models

 - [ArchivedMinecraftVersionInfo](docs/ArchivedMinecraftVersionInfo.md)
 - [AssetIndex](docs/AssetIndex.md)
 - [Library](docs/Library.md)
 - [OldSnapshot](docs/OldSnapshot.md)
 - [OldSnapshotsManifest](docs/OldSnapshotsManifest.md)


## Documentation for Authorization

All endpoints do not require authorization.
Authentication schemes defined for the API:

## Recommendation

It's recommended to create an instance of `ApiClient` per thread in a multithreaded environment to avoid any potential issues.

## Author

blah+oapicf@cliffano.com

