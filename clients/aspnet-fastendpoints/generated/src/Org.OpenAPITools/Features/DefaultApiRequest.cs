
using Org.OpenAPITools.Models;

namespace Org.OpenAPITools.Features;


public class GetArchivedMinecraftVersionInfoRequest
{
    /// <summary>
    /// Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
    /// </summary>
    [FastEndpoints.BindFrom("versionJsonId")]
    public string VersionJsonId { get; set; }
}
public class GetOldMinecraftSnapshotsRequest
{
}


