# PrismLauncherOldMcSnapsClient::OldSnapshot

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **id** | **String** | PrismLauncher&#39;s identifier for the Minecraft version. |  |
| **wiki** | **String** | Minecraft Wiki page for the version. |  |
| **url** | **String** | URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;. |  |
| **sha1** | **String** | SHA-1 digest of the archived client JAR. |  |
| **size** | **Integer** | Size of the archived client JAR in bytes. |  |
| **jar** | **String** | Direct URL of the archived Minecraft client JAR. |  |

## Example

```ruby
require 'prismlauncher_oldmcsnaps'

instance = PrismLauncherOldMcSnapsClient::OldSnapshot.new(
  id: b1_9-pre3,
  wiki: https://minecraft.wiki/w/Java_Edition_b1.9-pre3,
  url: https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json,
  sha1: 5b7fe76a602b7511c97740e36dc25040ccb6e76b,
  size: 2087104,
  jar: https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar
)
```

