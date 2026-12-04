require 'json'


MyApp.add_route('GET', '/download/Minecraft-JSONs/{versionJsonId}.json', {
  "resourcePath" => "/Default",
  "summary" => "Get archived Minecraft version info",
  "nickname" => "get_archived_minecraft_version_info",
  "responseClass" => "ArchivedMinecraftVersionInfo",
  "endpoint" => "/download/Minecraft-JSONs/{versionJsonId}.json",
  "notes" => "Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.",
  "parameters" => [
    {
      "name" => "version_json_id",
      "description" => "Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.",
      "dataType" => "String",
      "paramType" => "path",
    },
    ]}) do
  cross_origin
  # the guts live here

  {"message" => "yes, it worked"}.to_json
end


MyApp.add_route('GET', '/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json', {
  "resourcePath" => "/Default",
  "summary" => "Get old Minecraft snapshots manifest",
  "nickname" => "get_old_minecraft_snapshots",
  "responseClass" => "OldSnapshotsManifest",
  "endpoint" => "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json",
  "notes" => "Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.",
  "parameters" => [
    ]}) do
  cross_origin
  # the guts live here

  {"message" => "yes, it worked"}.to_json
end

