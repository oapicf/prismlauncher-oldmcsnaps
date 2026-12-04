goog.provide('API.Client.Library');

/**
 * Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 * @record
 */
API.Client.Library = function() {}

/**
 * Maven-style coordinate of the library.
 * @type {!string}
 * @export
 */
API.Client.Library.prototype.name;

/**
 * @type {!Object<!string, API.Client.AnyType>}
 * @export
 */
API.Client.Library.prototype.downloads;

/**
 * @type {!Object<!string, string>}
 * @export
 */
API.Client.Library.prototype.natives;

/**
 * @type {!Object<!string, API.Client.AnyType>}
 * @export
 */
API.Client.Library.prototype.extract;

/**
 * @type {!Array<!Object<!string, API.Client.AnyType>>}
 * @export
 */
API.Client.Library.prototype.rules;

