goog.provide('API.Client.AssetIndex');

/**
 * Reference to the Minecraft asset index used by the version.
 * @record
 */
API.Client.AssetIndex = function() {}

/**
 * @type {!string}
 * @export
 */
API.Client.AssetIndex.prototype.id;

/**
 * @type {!string}
 * @export
 */
API.Client.AssetIndex.prototype.sha1;

/**
 * @type {!number}
 * @export
 */
API.Client.AssetIndex.prototype.size;

/**
 * @type {!number}
 * @export
 */
API.Client.AssetIndex.prototype.totalSize;

/**
 * @type {!API.Client.URI}
 * @export
 */
API.Client.AssetIndex.prototype.url;

