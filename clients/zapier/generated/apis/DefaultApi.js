const samples = require('../samples/DefaultApi');
const ArchivedMinecraftVersionInfo = require('../models/ArchivedMinecraftVersionInfo');
const OldSnapshotsManifest = require('../models/OldSnapshotsManifest');
const utils = require('../utils/utils');

module.exports = {
    getArchivedMinecraftVersionInfo: {
        key: 'getArchivedMinecraftVersionInfo',
        noun: 'default',
        display: {
            label: 'Get archived Minecraft version info',
            description: 'Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.',
            hidden: false,
        },
        operation: {
            inputFields: [
                {
                    key: 'versionJsonId',
                    label: 'Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.',
                    type: 'string',
                    required: true,
                },
            ],
            outputFields: [
                ...ArchivedMinecraftVersionInfo.fields('', false),
            ],
            perform: async (z, bundle) => {
                const options = {
                    url: utils.replacePathParameters('https://raw.githubusercontent.com/download/Minecraft-JSONs/{versionJsonId}.json'),
                    method: 'GET',
                    removeMissingValuesFrom: { params: true, body: true },
                    headers: {
                        'Content-Type': '',
                        'Accept': 'application/json',
                    },
                    params: {
                    },
                    body: {
                    },
                }
                return z.request(utils.requestOptionsMiddleware(z, bundle, options)).then((response) => {
                    response.throwForStatus();
                    const results = utils.responseOptionsMiddleware(z, bundle, 'getArchivedMinecraftVersionInfo', response.json);
                    return results;
                })
            },
            sample: samples['ArchivedMinecraftVersionInfoSample']
        }
    },
    getOldMinecraftSnapshots: {
        key: 'getOldMinecraftSnapshots',
        noun: 'default',
        display: {
            label: 'Get old Minecraft snapshots manifest',
            description: 'Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.',
            hidden: false,
        },
        operation: {
            inputFields: [
            ],
            outputFields: [
                ...OldSnapshotsManifest.fields('', false),
            ],
            perform: async (z, bundle) => {
                const options = {
                    url: utils.replacePathParameters('https://raw.githubusercontent.com/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json'),
                    method: 'GET',
                    removeMissingValuesFrom: { params: true, body: true },
                    headers: {
                        'Content-Type': '',
                        'Accept': 'application/json',
                    },
                    params: {
                    },
                    body: {
                    },
                }
                return z.request(utils.requestOptionsMiddleware(z, bundle, options)).then((response) => {
                    response.throwForStatus();
                    const results = utils.responseOptionsMiddleware(z, bundle, 'getOldMinecraftSnapshots', response.json);
                    return results;
                })
            },
            sample: samples['OldSnapshotsManifestSample']
        }
    },
}
