namespace OpenAPI.Model

open System
open System.Collections.Generic
open Newtonsoft.Json

module OldSnapshot =

  //#region OldSnapshot

  [<CLIMutable>]
  type OldSnapshot = {
    [<JsonProperty(PropertyName = "id")>]
    Id : string;
    [<JsonProperty(PropertyName = "wiki")>]
    Wiki : string;
    [<JsonProperty(PropertyName = "url")>]
    Url : string;
    [<JsonProperty(PropertyName = "sha1")>]
    Sha1 : string;
    [<JsonProperty(PropertyName = "size")>]
    Size : int64;
    [<JsonProperty(PropertyName = "jar")>]
    Jar : string;
  }

  //#endregion
