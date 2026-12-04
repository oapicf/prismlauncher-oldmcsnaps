namespace OpenAPI.Model

open System
open System.Collections.Generic
open OpenAPI.Model.AnyType
open System.Collections.Generic

module AssetIndex =

  //#region AssetIndex


  type AssetIndex = {
    Id : string;
    Sha1 : string;
    Size : int64;
    TotalSize : int64;
    Url : string;
  }
  //#endregion
