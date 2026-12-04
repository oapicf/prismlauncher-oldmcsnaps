namespace OpenAPI.Model

open System
open System.Collections.Generic
open OpenAPI.Model.AnyType
open System.Collections.Generic

module Library =

  //#region Library


  type Library = {
    Name : string;
    Downloads : IDictionary<string, AnyType>;
    Natives : IDictionary<string, string>;
    Extract : IDictionary<string, AnyType>;
    Rules : IDictionary<string, AnyType>[];
  }
  //#endregion
