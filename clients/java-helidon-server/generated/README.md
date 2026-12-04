# Helidon SE Server with OpenAPI

## Build and run

With JDK11+
```bash
mvn package
java -jar target/openapi-java-server.jar
```

## Exercise the application

```
curl -X GET https://raw.githubusercontent.com/download/Minecraft-JSONs/{versionJsonId}.json
curl -X GET https://raw.githubusercontent.com/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json

```

## Try health and metrics

```
curl -s -X GET https://raw.githubusercontent.com/health
{"outcome":"UP",...
. . .

# Prometheus Format
curl -s -X GET https://raw.githubusercontent.com/metrics
# TYPE base:gc_g1_young_generation_count gauge
. . .

# JSON Format
curl -H 'Accept: application/json' -X GET https://raw.githubusercontent.com/metrics
{"base":...
. . .
```