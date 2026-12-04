goog.provide('API.Client.ArchivedMinecraftVersionInfo');

/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 * @record
 */
API.Client.ArchivedMinecraftVersionInfo = function() {}

/**
 * @type {!string}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.id;

/**
 * @type {!string}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.type;

/**
 * Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
 * @type {!string}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.time;

/**
 * Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
 * @type {!string}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.releaseTime;

/**
 * @type {!string}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.assets;

/**
 * @type {!API.Client.AssetIndex}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.assetIndex;

/**
 * @type {!string}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.mainClass;

/**
 * Legacy launcher argument template used by older version JSON files.
 * @type {!string}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.minecraftArguments;

/**
 * @type {!number}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.minimumLauncherVersion;

/**
 * @type {!Array<!API.Client.Library>}
 * @export
 */
API.Client.ArchivedMinecraftVersionInfo.prototype.libraries;

