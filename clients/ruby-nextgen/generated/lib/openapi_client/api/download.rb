# frozen_string_literal: true

module OpenapiClient
  module Api
    class Download
      def initialize(connection)
        @connection = connection
      end

      def minecraft_jsons_{version_json_id}/json(version_json_id:)
        raise ArgumentError, 'version_json_id is required' if version_json_id.nil?

        @connection.call(
          :GET,
          '/download/Minecraft-JSONs/{versionJsonId}.json'
            .gsub('{versionJsonId}', ERB::Util.url_encode(version_json_id.to_s)),
          type: OpenapiClient::Models::ArchivedMinecraftVersionInfo,
          auth: []
        )
      end
    end
  end
end
