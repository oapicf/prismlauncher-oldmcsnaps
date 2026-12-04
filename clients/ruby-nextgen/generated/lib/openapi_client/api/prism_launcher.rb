# frozen_string_literal: true

module OpenapiClient
  module Api
    class PrismLauncher
      def initialize(connection)
        @connection = connection
      end

      def meta_main_meta_common_mojang_minecraft_old_snapshots/json
        @connection.call(
          :GET,
          '/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json',
          type: OpenapiClient::Models::OldSnapshotsManifest,
          auth: []
        )
      end
    end
  end
end
