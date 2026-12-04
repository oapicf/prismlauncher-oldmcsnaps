/* eslint-disable no-unused-vars */
const Service = require('./Service');

/**
* Get archived Minecraft version info
* Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
*
* versionJsonId String Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
* returns ArchivedMinecraftVersionInfo
* */
const getArchivedMinecraftVersionInfo = ({ versionJsonId }) => new Promise(
  async (resolve, reject) => {
    try {
      resolve(Service.successResponse({
        versionJsonId,
      }));
    } catch (e) {
      reject(Service.rejectResponse(
        e.message || 'Invalid input',
        e.status || 405,
      ));
    }
  },
);
/**
* Get old Minecraft snapshots manifest
* Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
*
* returns OldSnapshotsManifest
* */
const getOldMinecraftSnapshots = () => new Promise(
  async (resolve, reject) => {
    try {
      resolve(Service.successResponse({
      }));
    } catch (e) {
      reject(Service.rejectResponse(
        e.message || 'Invalid input',
        e.status || 405,
      ));
    }
  },
);

module.exports = {
  getArchivedMinecraftVersionInfo,
  getOldMinecraftSnapshots,
};
