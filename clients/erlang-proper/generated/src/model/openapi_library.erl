-module(openapi_library).

-include("openapi.hrl").

-export([openapi_library/0]).

-export([openapi_library/1]).

-export_type([openapi_library/0]).

-type openapi_library() ::
  [ {'name', binary() }
  | {'downloads', map() }
  | {'natives', map() }
  | {'extract', map() }
  | {'rules', list(map()) }
  ].


openapi_library() ->
    openapi_library([]).

openapi_library(Fields) ->
  Default = [ {'name', binary() }
            , {'downloads', map() }
            , {'natives', map() }
            , {'extract', map() }
            , {'rules', list(map()) }
            ],
  lists:ukeymerge(1, lists:sort(Fields), lists:sort(Default)).

