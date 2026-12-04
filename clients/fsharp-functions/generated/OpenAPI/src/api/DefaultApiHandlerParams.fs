namespace OpenAPI

open OpenAPI.Model.ArchivedMinecraftVersionInfo
open OpenAPI.Model.OldSnapshotsManifest
open System.Collections.Generic
open System

module DefaultApiHandlerParams =

    //#region Path parameters
    [<CLIMutable>]
    type GetArchivedMinecraftVersionInfoPathParams = {
      versionJsonId : string ;
    }
    //#endregion


    type GetArchivedMinecraftVersionInfoStatusCode200Response = {
      content:ArchivedMinecraftVersionInfo;
      
    }

    type GetArchivedMinecraftVersionInfoStatusCode404Response = {
      content:string;
      
    }
    type GetArchivedMinecraftVersionInfoResult = GetArchivedMinecraftVersionInfoStatusCode200 of GetArchivedMinecraftVersionInfoStatusCode200Response|GetArchivedMinecraftVersionInfoStatusCode404 of GetArchivedMinecraftVersionInfoStatusCode404Response

    type GetArchivedMinecraftVersionInfoArgs = {
      pathParams:GetArchivedMinecraftVersionInfoPathParams;
    }


    type GetOldMinecraftSnapshotsStatusCode200Response = {
      content:OldSnapshotsManifest;
      
    }
    type GetOldMinecraftSnapshotsResult = GetOldMinecraftSnapshotsStatusCode200 of GetOldMinecraftSnapshotsStatusCode200Response

