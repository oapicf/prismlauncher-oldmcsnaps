namespace Org.OpenAPITools.Models;


/// <summary>
/// Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
/// </summary>
public class Library 
{
    public string Name { get; set; }
    public Dictionary<string, Object> Downloads { get; set; }
    public Dictionary<string, string> Natives { get; set; }
    public Dictionary<string, Object> Extract { get; set; }
    public List<Dictionary<string, Object>> Rules { get; set; }
}


