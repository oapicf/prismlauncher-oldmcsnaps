-module(openapi_library).

-export([encode/1]).

-export_type([openapi_library/0]).

-type openapi_library() ::
    #{ 'name' => binary(),
       'downloads' => maps:map(),
       'natives' => maps:map(),
       'extract' => maps:map(),
       'rules' => list()
     }.

encode(#{ 'name' := Name,
          'downloads' := Downloads,
          'natives' := Natives,
          'extract' := Extract,
          'rules' := Rules
        }) ->
    #{ 'name' => Name,
       'downloads' => Downloads,
       'natives' => Natives,
       'extract' => Extract,
       'rules' => Rules
     }.
