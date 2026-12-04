-module(openapi_default_api).

-export([get_archived_minecraft_version_info/2, get_archived_minecraft_version_info/3,
         get_old_minecraft_snapshots/1, get_old_minecraft_snapshots/2]).

-define(BASE_URL, <<"">>).

%% @doc Get archived Minecraft version info
%% Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
-spec get_archived_minecraft_version_info(ctx:ctx(), binary()) -> {ok, openapi_archived_minecraft_version_info:openapi_archived_minecraft_version_info(), openapi_utils:response_info()} | {ok, hackney:client_ref()} | {error, term(), openapi_utils:response_info()}.
get_archived_minecraft_version_info(Ctx, VersionJsonId) ->
    get_archived_minecraft_version_info(Ctx, VersionJsonId, #{}).

-spec get_archived_minecraft_version_info(ctx:ctx(), binary(), maps:map()) -> {ok, openapi_archived_minecraft_version_info:openapi_archived_minecraft_version_info(), openapi_utils:response_info()} | {ok, hackney:client_ref()} | {error, term(), openapi_utils:response_info()}.
get_archived_minecraft_version_info(Ctx, VersionJsonId, Optional) ->
    _OptionalParams = maps:get(params, Optional, #{}),
    Cfg = maps:get(cfg, Optional, application:get_env(openapi_api, config, #{})),

    Method = get,
    Path = [?BASE_URL, "/download/Minecraft-JSONs/", VersionJsonId, ".json"],
    QS = [],
    Headers = [],
    Body1 = [],
    ContentTypeHeader = openapi_utils:select_header_content_type([]),
    Opts = maps:get(hackney_opts, Optional, []),

    openapi_utils:request(Ctx, Method, Path, QS, ContentTypeHeader++Headers, Body1, Opts, Cfg).

%% @doc Get old Minecraft snapshots manifest
%% Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
-spec get_old_minecraft_snapshots(ctx:ctx()) -> {ok, openapi_old_snapshots_manifest:openapi_old_snapshots_manifest(), openapi_utils:response_info()} | {ok, hackney:client_ref()} | {error, term(), openapi_utils:response_info()}.
get_old_minecraft_snapshots(Ctx) ->
    get_old_minecraft_snapshots(Ctx, #{}).

-spec get_old_minecraft_snapshots(ctx:ctx(), maps:map()) -> {ok, openapi_old_snapshots_manifest:openapi_old_snapshots_manifest(), openapi_utils:response_info()} | {ok, hackney:client_ref()} | {error, term(), openapi_utils:response_info()}.
get_old_minecraft_snapshots(Ctx, Optional) ->
    _OptionalParams = maps:get(params, Optional, #{}),
    Cfg = maps:get(cfg, Optional, application:get_env(openapi_api, config, #{})),

    Method = get,
    Path = [?BASE_URL, "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"],
    QS = [],
    Headers = [],
    Body1 = [],
    ContentTypeHeader = openapi_utils:select_header_content_type([]),
    Opts = maps:get(hackney_opts, Optional, []),

    openapi_utils:request(Ctx, Method, Path, QS, ContentTypeHeader++Headers, Body1, Opts, Cfg).


