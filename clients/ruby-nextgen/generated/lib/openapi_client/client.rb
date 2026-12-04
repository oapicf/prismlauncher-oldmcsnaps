# frozen_string_literal: true

module OpenapiClient
  class Client
    attr_reader :configuration, :connection

    def initialize(base_url: nil, **options, &block)
      @configuration = Configuration.new(base_url: base_url, **options, &block)
      @connection = Connection.new(@configuration)
    end

    def prism_launcher
      @prism_launcher ||= OpenapiClient::Api::PrismLauncher.new(@connection)
    end

    def download
      @download ||= OpenapiClient::Api::Download.new(@connection)
    end
  end
end
