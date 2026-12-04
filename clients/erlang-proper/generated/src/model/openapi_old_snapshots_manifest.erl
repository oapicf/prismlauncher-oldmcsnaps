-module(openapi_old_snapshots_manifest).

-include("openapi.hrl").

-export([openapi_old_snapshots_manifest/0]).

-export([openapi_old_snapshots_manifest/1]).

-export_type([openapi_old_snapshots_manifest/0]).

-type openapi_old_snapshots_manifest() ::
  [ {'old_snapshots', list(openapi_old_snapshot:openapi_old_snapshot()) }
  ].


openapi_old_snapshots_manifest() ->
    openapi_old_snapshots_manifest([]).

openapi_old_snapshots_manifest(Fields) ->
  Default = [ {'old_snapshots', list(openapi_old_snapshot:openapi_old_snapshot()) }
            ],
  lists:ukeymerge(1, lists:sort(Fields), lists:sort(Default)).

