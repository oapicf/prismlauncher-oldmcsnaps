namespace Org.OpenAPITools.Models;


/// <summary>
/// Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
/// </summary>
public class ArchivedMinecraftVersionInfo 
{
    public string Id { get; set; }
    public string Type { get; set; }
    public string Time { get; set; }
    public string ReleaseTime { get; set; }
    public string Assets { get; set; }
    public AssetIndex AssetIndex { get; set; }
    public string MainClass { get; set; }
    public string MinecraftArguments { get; set; }
    public int MinimumLauncherVersion { get; set; }
    public List<Library> Libraries { get; set; }
}


