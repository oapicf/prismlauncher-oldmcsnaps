# PrismLauncher Old Minecraft Snapshots API Client


SDK-friendly OpenAPI description for PrismLauncher\'s old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.

## Requirements

- [Salesforce DX](https://www.salesforce.com/products/platform/products/salesforce-dx/)

If everything is set correctly:

- Running `sfdx version` in a command prompt should output something like:

  ```bash
  sfdx-cli/5.7.5-05549de (darwin-amd64) go1.7.5 sfdxstable
  ```

## Installation

1. Copy the output into your Salesforce DX folder - or alternatively deploy the output directly into the workspace.
2. Deploy the code via Salesforce DX to your Scratch Org

   ```bash
      sfdx force:source:push
   ```

3. If the API needs authentication update the Named Credential in Setup.
4. Run your Apex tests using

   ```bash
       sfdx sfdx force:apex:test:run
   ```

5. Retrieve the job id from the console and check the test results.

  ```bash
  sfdx force:apex:test:report -i theJobId
  ```

## Getting Started

Please follow the [installation](#installation) instruction and execute the following Apex code:

```java
OASDefaultApi api = new OASDefaultApi();

Map<String, Object> params = new Map<String, Object>{
    'versionJsonId' => b1.9-pre3
};

try {
    // cross your fingers
    OASArchivedMinecraftVersionInfo result = api.getArchivedMinecraftVersionInfo(params);
    System.debug(result);
} catch (OAS.ApiException e) {
    // ...handle your exceptions
}
```

## Documentation for API Endpoints

All URIs are relative to *https://raw.githubusercontent.com*

Class | Method | HTTP request | Description
------------ | ------------- | ------------- | -------------
*OASDefaultApi* | [**getArchivedMinecraftVersionInfo**](OASDefaultApi.md#getArchivedMinecraftVersionInfo) | **GET** /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info
*OASDefaultApi* | [**getOldMinecraftSnapshots**](OASDefaultApi.md#getOldMinecraftSnapshots) | **GET** /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest


## Documentation for Models

 - [OASArchivedMinecraftVersionInfo](OASArchivedMinecraftVersionInfo.md)
 - [OASAssetIndex](OASAssetIndex.md)
 - [OASLibrary](OASLibrary.md)
 - [OASOldSnapshot](OASOldSnapshot.md)
 - [OASOldSnapshotsManifest](OASOldSnapshotsManifest.md)


## Documentation for Authorization

Endpoints do not require authorization.


## Author

blah+oapicf@cliffano.com

