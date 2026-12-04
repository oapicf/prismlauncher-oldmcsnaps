using Org.OpenAPITools.Models;

namespace Org.OpenAPITools.Features;



/// <summary>
/// Get archived Minecraft version info
/// </summary>

public class GetArchivedMinecraftVersionInfoEndpoint : FastEndpoints.Endpoint<GetArchivedMinecraftVersionInfoRequest, ArchivedMinecraftVersionInfo>
{
    public override void Configure()
    {
        Get("/download/Minecraft-JSONs/{versionJsonId}.json");
        
        
        AllowAnonymous();
        
        Description(x =>
        {
            x.WithTags("default");
            FastEndpoints.RouteHandlerBuilderExtensions.ProducesProblemFE(x, 404);
        });

        Summary(s => {
            s.Summary = "Get archived Minecraft version info";
            s.RequestParam(r => r.VersionJsonId, "Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.");
            s.Responses[200] = "Archived Minecraft version metadata";
            s.Responses[404] = "Archived version JSON not found";
        });
    }

    public override async Task HandleAsync(GetArchivedMinecraftVersionInfoRequest req, CancellationToken ct)
    {
        //Response = new()
        //{
            //...
        //};
        //return Task.CompletedTask;
    }
}


/// <summary>
/// Get old Minecraft snapshots manifest
/// </summary>

public class GetOldMinecraftSnapshotsEndpoint : FastEndpoints.EndpointWithoutRequest<OldSnapshotsManifest>
{
    public override void Configure()
    {
        Get("/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json");
        
        
        AllowAnonymous();
        
        Description(x =>
        {
            x.WithTags("default");
        });

        Summary(s => {
            s.Summary = "Get old Minecraft snapshots manifest";
            s.Responses[200] = "Old Minecraft snapshots manifest";
        });
    }

    public override async Task HandleAsync(CancellationToken ct)
    {
        //Response = new()
        //{
            //...
        //};
        //return Task.CompletedTask;
    }
}

