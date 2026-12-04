namespace OpenAPI.Model

open System
open System.Collections.Generic
open Newtonsoft.Json
open OpenAPI.Model.OldSnapshot

module OldSnapshotsManifest =

  //#region OldSnapshotsManifest

  [<CLIMutable>]
  type OldSnapshotsManifest = {
    [<JsonProperty(PropertyName = "old_snapshots")>]
    OldSnapshots : OldSnapshot[];
  }

  //#endregion
