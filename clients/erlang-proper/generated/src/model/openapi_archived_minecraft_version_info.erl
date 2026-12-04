-module(openapi_archived_minecraft_version_info).

-include("openapi.hrl").

-export([openapi_archived_minecraft_version_info/0]).

-export([openapi_archived_minecraft_version_info/1]).

-export_type([openapi_archived_minecraft_version_info/0]).

-type openapi_archived_minecraft_version_info() ::
  [ {'id', binary() }
  | {'type', binary() }
  | {'time', binary() }
  | {'releaseTime', binary() }
  | {'assets', binary() }
  | {'assetIndex', openapi_asset_index:openapi_asset_index() }
  | {'mainClass', binary() }
  | {'minecraftArguments', binary() }
  | {'minimumLauncherVersion', integer() }
  | {'libraries', list(openapi_library:openapi_library()) }
  ].


openapi_archived_minecraft_version_info() ->
    openapi_archived_minecraft_version_info([]).

openapi_archived_minecraft_version_info(Fields) ->
  Default = [ {'id', binary() }
            , {'type', binary() }
            , {'time', binary() }
            , {'releaseTime', binary() }
            , {'assets', binary() }
            , {'assetIndex', openapi_asset_index:openapi_asset_index() }
            , {'mainClass', binary() }
            , {'minecraftArguments', binary() }
            , {'minimumLauncherVersion', integer() }
            , {'libraries', list(openapi_library:openapi_library()) }
            ],
  lists:ukeymerge(1, lists:sort(Fields), lists:sort(Default)).

