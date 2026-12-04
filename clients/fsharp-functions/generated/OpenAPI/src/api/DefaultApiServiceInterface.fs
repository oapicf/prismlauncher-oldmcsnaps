namespace OpenAPI
open DefaultApiHandlerParams
open System
open Microsoft.AspNetCore.Http


module DefaultApiServiceInterface =

    //#region Service interface
    type IDefaultApiService =
      abstract member GetArchivedMinecraftVersionInfo : unit -> GetArchivedMinecraftVersionInfoResult
      abstract member GetOldMinecraftSnapshots : unit -> GetOldMinecraftSnapshotsResult
    //#endregion