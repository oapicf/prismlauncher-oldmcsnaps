
# Table `Library`
(mapped from: Library)

## Properties
Name | Mapping | SQL Type | Default | Type | Description | Notes
---- | ------- | -------- | ------- | ---- | ----------- | -----
**name** | name | text |  | **kotlin.String** | Maven-style coordinate of the library. |  [optional]
**downloads** | downloads | blob |  | [**kotlin.collections.Map&lt;kotlin.String, kotlin.Any&gt;**](kotlin.Any.md) |  |  [optional]
**natives** | natives | blob |  | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** |  |  [optional]
**extract** | extract | blob |  | [**kotlin.collections.Map&lt;kotlin.String, kotlin.Any&gt;**](kotlin.Any.md) |  |  [optional]
**rules** | `One-To-Many` | `----` | `----`  | **kotlin.Array&lt;kotlin.collections.Map&lt;kotlin.String, kotlin.Any&gt;&gt;** |  |  [optional]






# **Table `LibraryRules`**
(mapped from: LibraryRules)

## Properties
Name | Mapping | SQL Type | Default | Type | Description | Notes
---- | ------- | -------- | ------- | ---- | ----------- | -----
library | library | long | | kotlin.Long | Primary Key | *one*
rules | rules | blob | | kotlin.collections.Map<kotlin.String, kotlin.Any> | Foreign Key | *many*



