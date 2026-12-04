namespace OpenAPI.Model

open System
open System.Collections.Generic
open Newtonsoft.Json
open OpenAPI.Model.AnyType
open System.Collections.Generic

module Library =

  //#region Library

  [<CLIMutable>]
  type Library = {
    [<JsonProperty(PropertyName = "name")>]
    Name : string;
    [<JsonProperty(PropertyName = "downloads")>]
    Downloads : IDictionary<string, AnyType>;
    [<JsonProperty(PropertyName = "natives")>]
    Natives : IDictionary<string, string>;
    [<JsonProperty(PropertyName = "extract")>]
    Extract : IDictionary<string, AnyType>;
    [<JsonProperty(PropertyName = "rules")>]
    Rules : IDictionary<string, AnyType>[];
  }

  //#endregion
