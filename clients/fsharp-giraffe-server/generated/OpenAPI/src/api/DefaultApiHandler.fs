namespace OpenAPI

open System.Collections.Generic
open Giraffe
open Microsoft.AspNetCore.Http
open FSharp.Control.Tasks.V2.ContextInsensitive
open DefaultApiHandlerParams
open DefaultApiServiceInterface
open DefaultApiServiceImplementation
open OpenAPI.Model.ArchivedMinecraftVersionInfo
open OpenAPI.Model.OldSnapshotsManifest

module DefaultApiHandler =

    /// <summary>
    /// 
    /// </summary>

    //#region GetArchivedMinecraftVersionInfo
    /// <summary>
    /// Get archived Minecraft version info
    /// </summary>

    let GetArchivedMinecraftVersionInfo (pathParams:GetArchivedMinecraftVersionInfoPathParams) : HttpHandler =
      fun (next : HttpFunc) (ctx : HttpContext) ->
        task {
          let serviceArgs = {    pathParams=pathParams;  } : GetArchivedMinecraftVersionInfoArgs
          let result = DefaultApiService.GetArchivedMinecraftVersionInfo ctx serviceArgs
          return! (match result with
                      | GetArchivedMinecraftVersionInfoStatusCode200 resolved ->
                            setStatusCode 200 >=> json resolved.content
                      | GetArchivedMinecraftVersionInfoStatusCode404 resolved ->
                            setStatusCode 404 >=> text resolved.content
          ) next ctx
        }
    //#endregion

    //#region GetOldMinecraftSnapshots
    /// <summary>
    /// Get old Minecraft snapshots manifest
    /// </summary>

    let GetOldMinecraftSnapshots  : HttpHandler =
      fun (next : HttpFunc) (ctx : HttpContext) ->
        task {
          let result = DefaultApiService.GetOldMinecraftSnapshots ctx 
          return! (match result with
                      | GetOldMinecraftSnapshotsStatusCode200 resolved ->
                            setStatusCode 200 >=> json resolved.content
          ) next ctx
        }
    //#endregion

