-module(openapi_asset_index).

-include("openapi.hrl").

-export([openapi_asset_index/0]).

-export([openapi_asset_index/1]).

-export_type([openapi_asset_index/0]).

-type openapi_asset_index() ::
  [ {'id', binary() }
  | {'sha1', binary() }
  | {'size', integer() }
  | {'totalSize', integer() }
  | {'url', openapi_u_ri:openapi_u_ri() }
  ].


openapi_asset_index() ->
    openapi_asset_index([]).

openapi_asset_index(Fields) ->
  Default = [ {'id', binary() }
            , {'sha1', binary() }
            , {'size', integer(0) }
            , {'totalSize', integer(0) }
            , {'url', binary() }
            ],
  lists:ukeymerge(1, lists:sort(Fields), lists:sort(Default)).

