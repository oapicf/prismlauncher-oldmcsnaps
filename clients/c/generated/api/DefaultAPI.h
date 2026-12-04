#include <stdlib.h>
#include <stdio.h>
#include "../include/apiClient.h"
#include "../include/list.h"
#include "../external/cJSON.h"
#include "../include/keyValuePair.h"
#include "../include/binary.h"
#include "../model/archived_minecraft_version_info.h"
#include "../model/old_snapshots_manifest.h"


// Get archived Minecraft version info
//
// Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
//
archived_minecraft_version_info_t*
DefaultAPI_getArchivedMinecraftVersionInfo(apiClient_t *apiClient, char *versionJsonId);


// Get old Minecraft snapshots manifest
//
// Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
//
old_snapshots_manifest_t*
DefaultAPI_getOldMinecraftSnapshots(apiClient_t *apiClient);


