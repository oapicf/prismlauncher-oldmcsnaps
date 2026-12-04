-module(openapi_archived_minecraft_version_info).

-export([encode/1]).

-export_type([openapi_archived_minecraft_version_info/0]).

-type openapi_archived_minecraft_version_info() ::
    #{ 'id' => binary(),
       'type' => binary(),
       'time' => binary(),
       'releaseTime' => binary(),
       'assets' => binary(),
       'assetIndex' => openapi_asset_index:openapi_asset_index(),
       'mainClass' => binary(),
       'minecraftArguments' => binary(),
       'minimumLauncherVersion' => integer(),
       'libraries' => list()
     }.

encode(#{ 'id' := Id,
          'type' := Type,
          'time' := Time,
          'releaseTime' := ReleaseTime,
          'assets' := Assets,
          'assetIndex' := AssetIndex,
          'mainClass' := MainClass,
          'minecraftArguments' := MinecraftArguments,
          'minimumLauncherVersion' := MinimumLauncherVersion,
          'libraries' := Libraries
        }) ->
    #{ 'id' => Id,
       'type' => Type,
       'time' => Time,
       'releaseTime' => ReleaseTime,
       'assets' => Assets,
       'assetIndex' => AssetIndex,
       'mainClass' => MainClass,
       'minecraftArguments' => MinecraftArguments,
       'minimumLauncherVersion' => MinimumLauncherVersion,
       'libraries' => Libraries
     }.
