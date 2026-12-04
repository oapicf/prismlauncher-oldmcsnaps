#include "DefaultApi.h"

using namespace Tiny;



        Response<
            ArchivedMinecraftVersionInfo&lt;std::string, AnyType&gt;
        >
        DefaultApi::
        getArchivedMinecraftVersionInfo(
            
            std::string versionJsonId
            
        )
        {
            std::string url = basepath + "/download/Minecraft-JSONs/{versionJsonId}.json"; //versionJsonId 


            // Headers  | 

            // Query    | 

            // Form     | 



                std::string s_versionJsonId("{");
                s_versionJsonId.append("versionJsonId");
                s_versionJsonId.append("}");

                int pos = url.find(s_versionJsonId);

                url.erase(pos, s_versionJsonId.length());
                url.insert(pos, stringify(versionJsonId));


            std::string payload = "";
            // Send Request
            // METHOD | GET
            // Body     | 
            int httpCode = sendRequest(url, "GET", reinterpret_cast<uint8_t*>(&payload[0]), payload.length());

            // Handle Request
            String output = getResponseBody();
            std::string output_string = output.c_str();




            ArchivedMinecraftVersionInfo&lt;std::string, AnyType&gt; obj(output_string);


            Response<ArchivedMinecraftVersionInfo&lt;std::string, AnyType&gt;> response(obj, httpCode);
            return response;
        }

        Response<
            OldSnapshotsManifest
        >
        DefaultApi::
        getOldMinecraftSnapshots(
        )
        {
            std::string url = basepath + "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"; //


            // Headers  | 

            // Query    | 

            // Form     | 





            std::string payload = "";
            // Send Request
            // METHOD | GET
            // Body     | 
            int httpCode = sendRequest(url, "GET", reinterpret_cast<uint8_t*>(&payload[0]), payload.length());

            // Handle Request
            String output = getResponseBody();
            std::string output_string = output.c_str();




            OldSnapshotsManifest obj(output_string);


            Response<OldSnapshotsManifest> response(obj, httpCode);
            return response;
        }



