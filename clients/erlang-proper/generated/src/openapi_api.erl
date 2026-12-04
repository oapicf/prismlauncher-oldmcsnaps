-module(openapi_api).

-export([ get_archived_minecraft_version_info/1
        , get_old_minecraft_snapshots/0
        ]).

-define(BASE_URL, "").

%% @doc Get archived Minecraft version info
%% Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
-spec get_archived_minecraft_version_info(binary()) ->
  openapi_utils:response().
get_archived_minecraft_version_info(VersionJsonId) ->
  Method      = get,
  Host        = application:get_env(openapi, host, "http://localhost:8080"),
  Path        = ["/download/Minecraft-JSONs/", VersionJsonId, ".json"],

  openapi_utils:request(Method, [Host, ?BASE_URL, Path]).

%% @doc Get old Minecraft snapshots manifest
%% Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
-spec get_old_minecraft_snapshots() ->
  openapi_utils:response().
get_old_minecraft_snapshots() ->
  Method      = get,
  Host        = application:get_env(openapi, host, "http://localhost:8080"),
  Path        = ["/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"],

  openapi_utils:request(Method, [Host, ?BASE_URL, Path]).

