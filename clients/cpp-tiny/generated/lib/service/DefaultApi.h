#ifndef TINY_CPP_CLIENT_DefaultApi_H_
#define TINY_CPP_CLIENT_DefaultApi_H_


#include "Response.h"
#include "Arduino.h"
#include "Service.h"
#include "Helpers.h"
#include <list>

#include "ArchivedMinecraftVersionInfo.h"
#include "OldSnapshotsManifest.h"

namespace Tiny {

/**
 *  Class 
 * Generated with openapi::tiny-cpp-client
 */

class DefaultApi : public Service {
public:
    DefaultApi() = default;

    virtual ~DefaultApi();

    /**
    * Get archived Minecraft version info.
    *
    * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
    * \param versionJsonId Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`. *Required*
    */
    Response<
                ArchivedMinecraftVersionInfo&lt;std::string, AnyType&gt;
        >
    getArchivedMinecraftVersionInfo(
            
            std::string versionJsonId
            
    );
    /**
    * Get old Minecraft snapshots manifest.
    *
    * Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
    */
    Response<
                OldSnapshotsManifest
        >
    getOldMinecraftSnapshots(
    );
}; 

} 

#endif /* TINY_CPP_CLIENT_DefaultApi_H_ */