namespace OpenAPI

open DefaultApiHandlerParams
open DefaultApiServiceImplementation
open Microsoft.AspNetCore.Mvc
open Microsoft.AspNetCore.Http
open Newtonsoft.Json
open Microsoft.Azure.WebJobs
open System.IO

module DefaultApiHandlers =

    /// <summary>
    /// 
    /// </summary>

    //#region GetArchivedMinecraftVersionInfo
    /// <summary>
    /// Get archived Minecraft version info
    /// </summary>
   [<FunctionName("GetArchivedMinecraftVersionInfo")>]
    let GetArchivedMinecraftVersionInfo
        ([<HttpTrigger(Extensions.Http.AuthorizationLevel.Anonymous, "GET", Route = "/download/Minecraft-JSONs/{versionJsonId}.json")>]
        req:HttpRequest ) =

      let result = DefaultApiService.GetArchivedMinecraftVersionInfo ()
      match result with
      | GetArchivedMinecraftVersionInfoStatusCode200 resolved ->
          let content = JsonConvert.SerializeObject resolved.content
          let responseContentType = "application/json"
          ContentResult(Content = content, ContentType = responseContentType, StatusCode = System.Nullable(200))
      | GetArchivedMinecraftVersionInfoStatusCode404 resolved ->
          let content = resolved.content
          let responseContentType = "text/plain"
          ContentResult(Content = content, ContentType = responseContentType, StatusCode = System.Nullable(404))

    //#region GetOldMinecraftSnapshots
    /// <summary>
    /// Get old Minecraft snapshots manifest
    /// </summary>
   [<FunctionName("GetOldMinecraftSnapshots")>]
    let GetOldMinecraftSnapshots
        ([<HttpTrigger(Extensions.Http.AuthorizationLevel.Anonymous, "GET", Route = "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")>]
        req:HttpRequest ) =

      let result = DefaultApiService.GetOldMinecraftSnapshots ()
      match result with
      | GetOldMinecraftSnapshotsStatusCode200 resolved ->
          let content = JsonConvert.SerializeObject resolved.content
          let responseContentType = "application/json"
          ContentResult(Content = content, ContentType = responseContentType, StatusCode = System.Nullable(200))

