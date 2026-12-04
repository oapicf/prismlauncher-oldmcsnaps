import Config

# config/runtime.exs is executed for all environments, including
# during releases. It is executed after compilation and before the
# system starts, so it is typically used to load production configuration
# and secrets from environment variables or elsewhere. Do not define
# any compile-time configuration in here, as it won't be applied.
# The block below contains prod specific runtime configuration.

if base_url = System.get_env("PRISM_LAUNCHER_OLD_MINECRAFT_SNAPSHOTS_BASE_URI") do
  config :prism_launcher_old_minecraft_snapshots, base_url: base_url
end
