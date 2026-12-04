goog.provide('API.Client.OldSnapshot');

/**
 * @record
 */
API.Client.OldSnapshot = function() {}

/**
 * PrismLauncher's identifier for the Minecraft version.
 * @type {!string}
 * @export
 */
API.Client.OldSnapshot.prototype.id;

/**
 * Minecraft Wiki page for the version.
 * @type {!API.Client.URI}
 * @export
 */
API.Client.OldSnapshot.prototype.wiki;

/**
 * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
 * @type {!API.Client.URI}
 * @export
 */
API.Client.OldSnapshot.prototype.url;

/**
 * SHA-1 digest of the archived client JAR.
 * @type {!string}
 * @export
 */
API.Client.OldSnapshot.prototype.sha1;

/**
 * Size of the archived client JAR in bytes.
 * @type {!number}
 * @export
 */
API.Client.OldSnapshot.prototype.size;

/**
 * Direct URL of the archived Minecraft client JAR.
 * @type {!API.Client.URI}
 * @export
 */
API.Client.OldSnapshot.prototype.jar;

