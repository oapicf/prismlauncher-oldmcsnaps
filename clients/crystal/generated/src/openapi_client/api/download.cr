require "json"

module OpenAPIClient
  module Api
  class Download
    def initialize(@conn : Connection); end

    # Get archived Minecraft version info Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
    def minecraft_jsons_version_json_id_json(version_json_id : String) : Response(OpenAPIClient::ArchivedMinecraftVersionInfo)
      @conn.request(OpenAPIClient::ArchivedMinecraftVersionInfo,
        method: :GET,
        path: "/download/Minecraft-JSONs/{versionJsonId}.json".sub("{versionJsonId}", OpenAPIClient.enc(version_json_id)),
        accept: %w[application/json],
        auth: %w[])
    end
  end
  end

end
