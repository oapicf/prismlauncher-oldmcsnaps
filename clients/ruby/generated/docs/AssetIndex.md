# PrismLauncherOldMcSnapsClient::AssetIndex

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **id** | **String** |  | [optional] |
| **sha1** | **String** |  | [optional] |
| **size** | **Integer** |  | [optional] |
| **total_size** | **Integer** |  | [optional] |
| **url** | **String** |  | [optional] |

## Example

```ruby
require 'prismlauncher_oldmcsnaps'

instance = PrismLauncherOldMcSnapsClient::AssetIndex.new(
  id: pre-1.6,
  sha1: 4759bad2824e419da9db32861fcdc3a274336532,
  size: 73813,
  total_size: 49381897,
  url: https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json
)
```

