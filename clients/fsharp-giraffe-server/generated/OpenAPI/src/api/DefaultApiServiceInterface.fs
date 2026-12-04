namespace OpenAPI
open DefaultApiHandlerParams
open System
open Giraffe
open Microsoft.AspNetCore.Http


module DefaultApiServiceInterface =

    //#region Service interface
    type IDefaultApiService =
      abstract member GetArchivedMinecraftVersionInfo:HttpContext -> GetArchivedMinecraftVersionInfoArgs->GetArchivedMinecraftVersionInfoResult
      abstract member GetOldMinecraftSnapshots:HttpContext ->GetOldMinecraftSnapshotsResult
    //#endregion