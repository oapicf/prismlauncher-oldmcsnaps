# Documentation for OpenAPI Petstore
This is a client generator for microcontrollers on the Espressif32 platform and the Arduino framework
After the client have been generated, you have to change these following variables:
- root.cert | Provide your service root certificate.
- src/main.cpp | Change wifi name
- src/main.cpp | Change wifi password
- lib/service/AbstractService.h | Change to your url

# Documentation for PrismLauncher Old Minecraft Snapshots 0.1.0 Tiny client cpp (Arduino) 

The project is structured like this:
```
samples/client/petstore/tiny/cpp/
├── lib
│   ├── Models
│   ├── service
│   └── TestFiles
├── platformio.ini
├── pre_compiling_bourne.py
├── README.md
├── root.cert
├── src
│   └── main.cpp
└── test
    └── RunTests.cpp
```

All URIs are relative to https://raw.githubusercontent.comhttps://raw.githubusercontent.com

### DefaultApi
|Method | HTTP request | Description|
|------------- | ------------- | -------------|
|*getArchivedMinecraftVersionInfo* | *GET* /download/Minecraft-JSONs/{versionJsonId}.json | Get archived Minecraft version info.|
|*getOldMinecraftSnapshots* | *GET* /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json | Get old Minecraft snapshots manifest.|


## What are the Model files for the data structures/objects?
|Class | Description|
|------------- | -------------|
|*ArchivedMinecraftVersionInfo* | Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.|
|*AssetIndex* | Reference to the Minecraft asset index used by the version.|
|*Library* | Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.|
|*OldSnapshot* | |
|*OldSnapshotsManifest* | |

