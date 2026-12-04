namespace OpenAPI.Model

open System
open System.Collections.Generic
open Newtonsoft.Json
open OpenAPI.Model.AnyType
open System.Collections.Generic

module AssetIndex =

  //#region AssetIndex

  [<CLIMutable>]
  type AssetIndex = {
    [<JsonProperty(PropertyName = "id")>]
    Id : string;
    [<JsonProperty(PropertyName = "sha1")>]
    Sha1 : string;
    [<JsonProperty(PropertyName = "size")>]
    Size : int64;
    [<JsonProperty(PropertyName = "totalSize")>]
    TotalSize : int64;
    [<JsonProperty(PropertyName = "url")>]
    Url : string;
  }

  //#endregion
