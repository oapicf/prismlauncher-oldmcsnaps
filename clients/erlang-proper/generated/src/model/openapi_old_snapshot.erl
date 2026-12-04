-module(openapi_old_snapshot).

-include("openapi.hrl").

-export([openapi_old_snapshot/0]).

-export([openapi_old_snapshot/1]).

-export_type([openapi_old_snapshot/0]).

-type openapi_old_snapshot() ::
  [ {'id', binary() }
  | {'wiki', openapi_u_ri:openapi_u_ri() }
  | {'url', openapi_u_ri:openapi_u_ri() }
  | {'sha1', binary() }
  | {'size', integer() }
  | {'jar', openapi_u_ri:openapi_u_ri() }
  ].


openapi_old_snapshot() ->
    openapi_old_snapshot([]).

openapi_old_snapshot(Fields) ->
  Default = [ {'id', binary() }
            , {'wiki', binary() }
            , {'url', binary() }
            , {'sha1', binary() }
            , {'size', integer(0) }
            , {'jar', binary() }
            ],
  lists:ukeymerge(1, lists:sort(Fields), lists:sort(Default)).

