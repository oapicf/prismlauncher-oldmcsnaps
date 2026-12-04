namespace OpenAPI.Model

open System
open System.Collections.Generic
open Newtonsoft.Json
open OpenAPI.Model.AnyType
open OpenAPI.Model.AssetIndex
open OpenAPI.Model.Library
open System.Collections.Generic

module ArchivedMinecraftVersionInfo =

  //#region ArchivedMinecraftVersionInfo

  [<CLIMutable>]
  type ArchivedMinecraftVersionInfo = {
    [<JsonProperty(PropertyName = "id")>]
    Id : string;
    [<JsonProperty(PropertyName = "type")>]
    Type : string;
    [<JsonProperty(PropertyName = "time")>]
    Time : string;
    [<JsonProperty(PropertyName = "releaseTime")>]
    ReleaseTime : string;
    [<JsonProperty(PropertyName = "assets")>]
    Assets : string;
    [<JsonProperty(PropertyName = "assetIndex")>]
    AssetIndex : AssetIndex;
    [<JsonProperty(PropertyName = "mainClass")>]
    MainClass : string;
    [<JsonProperty(PropertyName = "minecraftArguments")>]
    MinecraftArguments : string;
    [<JsonProperty(PropertyName = "minimumLauncherVersion")>]
    MinimumLauncherVersion : int;
    [<JsonProperty(PropertyName = "libraries")>]
    Libraries : Library[];
  }

  //#endregion
