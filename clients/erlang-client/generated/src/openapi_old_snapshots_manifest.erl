-module(openapi_old_snapshots_manifest).

-export([encode/1]).

-export_type([openapi_old_snapshots_manifest/0]).

-type openapi_old_snapshots_manifest() ::
    #{ 'old_snapshots' := list()
     }.

encode(#{ 'old_snapshots' := OldSnapshots
        }) ->
    #{ 'old_snapshots' => OldSnapshots
     }.
