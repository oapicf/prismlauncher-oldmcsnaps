require "json"

module OpenAPIClient
  module Api
  class PrismLauncher
    def initialize(@conn : Connection); end

    # Get old Minecraft snapshots manifest Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
    def meta_main_meta_common_mojang_minecraft_old_snapshots_json() : Response(OpenAPIClient::OldSnapshotsManifest)
      @conn.request(OpenAPIClient::OldSnapshotsManifest,
        method: :GET,
        path: "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json",
        accept: %w[application/json],
        auth: %w[])
    end
  end
  end

end
