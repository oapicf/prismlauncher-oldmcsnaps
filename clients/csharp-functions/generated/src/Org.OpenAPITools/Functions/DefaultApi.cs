using System.IO;
using System.Net;
using System.Threading.Tasks;
using System.ComponentModel.DataAnnotations;
using Microsoft.AspNetCore.Http;
using Microsoft.AspNetCore.Mvc;
using Microsoft.Azure.WebJobs;
using Microsoft.Azure.WebJobs.Extensions.Http;
using Microsoft.Azure.WebJobs.Extensions.OpenApi.Core.Attributes;
using Microsoft.Azure.WebJobs.Extensions.OpenApi.Core.Enums;
using Microsoft.Extensions.Logging;
using Microsoft.OpenApi.Models;
using Newtonsoft.Json;
using Org.OpenAPITools.Models;

namespace Org.OpenAPITools.Functions
{ 
    public partial class DefaultApi
    { 
        [FunctionName("DefaultApi_GetArchivedMinecraftVersionInfo")]
        public async Task<ActionResult<ArchivedMinecraftVersionInfo>> _GetArchivedMinecraftVersionInfo([HttpTrigger(AuthorizationLevel.Anonymous, "Get", Route = "download/Minecraft-JSONs/{versionJsonId}.json")]HttpRequest req, ExecutionContext context, string versionJsonId)
        {
            var method = this.GetType().GetMethod("GetArchivedMinecraftVersionInfo");
            return method != null
                ? (await ((Task<ArchivedMinecraftVersionInfo>)method.Invoke(this, new object[] { req, context, versionJsonId })).ConfigureAwait(false))
                : new StatusCodeResult((int)HttpStatusCode.NotImplemented);
        }

        [FunctionName("DefaultApi_GetOldMinecraftSnapshots")]
        public async Task<ActionResult<OldSnapshotsManifest>> _GetOldMinecraftSnapshots([HttpTrigger(AuthorizationLevel.Anonymous, "Get", Route = "PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json")]HttpRequest req, ExecutionContext context)
        {
            var method = this.GetType().GetMethod("GetOldMinecraftSnapshots");
            return method != null
                ? (await ((Task<OldSnapshotsManifest>)method.Invoke(this, new object[] { req, context })).ConfigureAwait(false))
                : new StatusCodeResult((int)HttpStatusCode.NotImplemented);
        }
    }
}
