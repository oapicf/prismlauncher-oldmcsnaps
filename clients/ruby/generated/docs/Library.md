# PrismLauncherOldMcSnapsClient::Library

## Properties

| Name | Type | Description | Notes |
| ---- | ---- | ----------- | ----- |
| **name** | **String** | Maven-style coordinate of the library. | [optional] |
| **downloads** | **Hash&lt;String, Object&gt;** |  | [optional] |
| **natives** | **Hash&lt;String, String&gt;** |  | [optional] |
| **extract** | **Hash&lt;String, Object&gt;** |  | [optional] |
| **rules** | **Array&lt;Hash&lt;String, Object&gt;&gt;** |  | [optional] |

## Example

```ruby
require 'prismlauncher_oldmcsnaps'

instance = PrismLauncherOldMcSnapsClient::Library.new(
  name: net.minecraft:launchwrapper:1.5,
  downloads: null,
  natives: null,
  extract: null,
  rules: null
)
```

