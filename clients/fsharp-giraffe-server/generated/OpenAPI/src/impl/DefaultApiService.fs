namespace OpenAPI
open OpenAPI.Model.ArchivedMinecraftVersionInfo
open OpenAPI.Model.OldSnapshotsManifest
open DefaultApiHandlerParams
open DefaultApiServiceInterface
open System.Collections.Generic
open System
open Giraffe

module DefaultApiServiceImplementation =

    //#region Service implementation
    type DefaultApiServiceImpl() =
      interface IDefaultApiService with

        member this.GetArchivedMinecraftVersionInfo ctx args =
          if true then
            let content = "Archived Minecraft version metadata" :> obj :?> ArchivedMinecraftVersionInfo // this cast is obviously wrong, and is only intended to allow generated project to compile   
            GetArchivedMinecraftVersionInfoStatusCode200 { content = content }
          else
            let content = "Archived version JSON not found" 
            GetArchivedMinecraftVersionInfoStatusCode404 { content = content }

        member this.GetOldMinecraftSnapshots ctx  =
            let content = "Old Minecraft snapshots manifest" :> obj :?> OldSnapshotsManifest // this cast is obviously wrong, and is only intended to allow generated project to compile   
            GetOldMinecraftSnapshotsStatusCode200 { content = content }

      //#endregion

    let DefaultApiService = DefaultApiServiceImpl() :> IDefaultApiService