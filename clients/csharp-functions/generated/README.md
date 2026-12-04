# Org.OpenAPITools - Azure Functions v4 Server

SDK-friendly OpenAPI description for PrismLauncher's old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.

## Run

Linux/OS X:

```
sh build.sh
```

Windows:

```
build.bat
```
## Run in Docker

```
cd src/Org.OpenAPITools
docker build -t org.openapitools .
docker run -p 5000:8080 org.openapitools
```
