#ifndef _DefaultManager_H_
#define _DefaultManager_H_

#include <string>
#include <cstring>
#include <list>
#include <glib.h>
#include "ArchivedMinecraftVersionInfo.h"
#include "OldSnapshotsManifest.h"
#include "Error.h"

/** \defgroup Operations API Endpoints
 *  Classes containing all the functions for calling API endpoints
 *
 */

namespace Tizen{
namespace ArtikCloud {
/** \addtogroup Default Default
 * \ingroup Operations
 *  @{
 */
class DefaultManager {
public:
	DefaultManager();
	virtual ~DefaultManager();

/*! \brief Get archived Minecraft version info. *Synchronous*
 *
 * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
 * \param versionJsonId Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`. *Required*
 * \param handler The callback function to be invoked on completion. *Required*
 * \param accessToken The Authorization token. *Required*
 * \param userData The user data to be passed to the callback function.
 */
bool getArchivedMinecraftVersionInfoSync(char * accessToken,
	std::string versionJsonId, 
	void(* handler)(ArchivedMinecraftVersionInfo, Error, void* )
	, void* userData);

/*! \brief Get archived Minecraft version info. *Asynchronous*
 *
 * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
 * \param versionJsonId Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`. *Required*
 * \param handler The callback function to be invoked on completion. *Required*
 * \param accessToken The Authorization token. *Required*
 * \param userData The user data to be passed to the callback function.
 */
bool getArchivedMinecraftVersionInfoAsync(char * accessToken,
	std::string versionJsonId, 
	void(* handler)(ArchivedMinecraftVersionInfo, Error, void* )
	, void* userData);


/*! \brief Get old Minecraft snapshots manifest. *Synchronous*
 *
 * Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
 * \param handler The callback function to be invoked on completion. *Required*
 * \param accessToken The Authorization token. *Required*
 * \param userData The user data to be passed to the callback function.
 */
bool getOldMinecraftSnapshotsSync(char * accessToken,
	
	void(* handler)(OldSnapshotsManifest, Error, void* )
	, void* userData);

/*! \brief Get old Minecraft snapshots manifest. *Asynchronous*
 *
 * Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
 * \param handler The callback function to be invoked on completion. *Required*
 * \param accessToken The Authorization token. *Required*
 * \param userData The user data to be passed to the callback function.
 */
bool getOldMinecraftSnapshotsAsync(char * accessToken,
	
	void(* handler)(OldSnapshotsManifest, Error, void* )
	, void* userData);



	static std::string getBasePath()
	{
		return "https://raw.githubusercontent.com";
	}
};
/** @}*/

}
}
#endif /* DefaultManager_H_ */
