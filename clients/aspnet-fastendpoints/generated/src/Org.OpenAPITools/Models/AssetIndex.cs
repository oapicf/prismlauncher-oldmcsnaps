namespace Org.OpenAPITools.Models;


/// <summary>
/// Reference to the Minecraft asset index used by the version.
/// </summary>
public class AssetIndex 
{
    public string Id { get; set; }
    public string Sha1 { get; set; }
    public long Size { get; set; }
    public long TotalSize { get; set; }
    public string Url { get; set; }
}


