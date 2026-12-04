--  PrismLauncher Old Minecraft Snapshots
--  SDK_friendly OpenAPI description for PrismLauncher's old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.
--  ------------ EDIT NOTE ------------
--  This file was generated with openapi-generator.  You can modify it to implement
--  the server.  After you modify this file, you should add the following line
--  to the .openapi-generator-ignore file:
--
--  src/-servers.ads
--
--  Then, you can drop this edit note comment.
--  ------------ EDIT NOTE ------------
with Swagger.Servers;
with .Models;
with .Skeletons;

package .Servers is
   pragma Warnings (Off, "*use clause for package*");
   use .Models;
   type Server_Type is limited new .Skeletons.Server_Type with null record;


   --  Get archived Minecraft version info
   --  Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
   overriding
   procedure Get_Archived_Minecraft_Version_Info
      (Server : in out Server_Type;
       Version_Json_Id : in Swagger.UString;
       Result  : out .Models.ArchivedMinecraftVersionInfo_Type;
       Context : in out Swagger.Servers.Context_Type);

   --  Get old Minecraft snapshots manifest
   --  Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
   overriding
   procedure Get_Old_Minecraft_Snapshots
      (Server : in out Server_Type
       ;
       Result  : out .Models.OldSnapshotsManifest_Type;
       Context : in out Swagger.Servers.Context_Type);

   package Server_Impl is
      new .Skeletons.Shared_Instance (Server_Type);

end .Servers;
