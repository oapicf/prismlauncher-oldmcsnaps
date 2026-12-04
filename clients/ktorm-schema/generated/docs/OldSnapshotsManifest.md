
# Table `OldSnapshotsManifest`
(mapped from: OldSnapshotsManifest)

## Properties
Name | Mapping | SQL Type | Default | Type | Description | Notes
---- | ------- | -------- | ------- | ---- | ----------- | -----
**oldSnapshots** | `One-To-Many` | `----` | `----`  | [**kotlin.Array&lt;OldSnapshot&gt;**](OldSnapshot.md) |  | 


# **Table `OldSnapshotsManifestOldSnapshot`**
(mapped from: OldSnapshotsManifestOldSnapshot)

## Properties
Name | Mapping | SQL Type | Default | Type | Description | Notes
---- | ------- | -------- | ------- | ---- | ----------- | -----
oldSnapshotsManifest | oldSnapshotsManifest | long | | kotlin.Long | Primary Key | *one*
oldSnapshot | oldSnapshot | long | | kotlin.Long | Foreign Key | *many*



