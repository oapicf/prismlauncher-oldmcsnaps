namespace OpenAPI.Model

open System
open System.Collections.Generic

module OldSnapshot =

  //#region OldSnapshot


  type OldSnapshot = {
    Id : string;
    Wiki : string;
    Url : string;
    Sha1 : string;
    Size : int64;
    Jar : string;
  }
  //#endregion
