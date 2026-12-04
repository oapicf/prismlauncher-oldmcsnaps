namespace OpenAPI.Model

open System
open System.Collections.Generic
open OpenAPI.Model.AnyType
open OpenAPI.Model.AssetIndex
open OpenAPI.Model.Library
open System.Collections.Generic

module ArchivedMinecraftVersionInfo =

  //#region ArchivedMinecraftVersionInfo


  type ArchivedMinecraftVersionInfo = {
    Id : string;
    Type : string;
    Time : string;
    ReleaseTime : string;
    Assets : string;
    AssetIndex : AssetIndex;
    MainClass : string;
    MinecraftArguments : string;
    MinimumLauncherVersion : int;
    Libraries : Library[];
  }
  //#endregion
