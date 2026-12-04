-module(openapi_old_snapshot).

-export([encode/1]).

-export_type([openapi_old_snapshot/0]).

-type openapi_old_snapshot() ::
    #{ 'id' := binary(),
       'wiki' := openapi_u_ri:openapi_u_ri(),
       'url' := openapi_u_ri:openapi_u_ri(),
       'sha1' := binary(),
       'size' := integer(),
       'jar' := openapi_u_ri:openapi_u_ri()
     }.

encode(#{ 'id' := Id,
          'wiki' := Wiki,
          'url' := Url,
          'sha1' := Sha1,
          'size' := Size,
          'jar' := Jar
        }) ->
    #{ 'id' => Id,
       'wiki' => Wiki,
       'url' => Url,
       'sha1' => Sha1,
       'size' => Size,
       'jar' => Jar
     }.
