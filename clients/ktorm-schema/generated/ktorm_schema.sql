

-- --------------------------------------------------------------------------
-- Table structure for table `ArchivedMinecraftVersionInfo` generated from model 'archivedMinecraftVersionInfo'
-- Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
--

CREATE TABLE IF NOT EXISTS `ArchivedMinecraftVersionInfo` (
  `id` text PRIMARY KEY,
  `type` text,
  `time` text /*Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.*/,
  `releaseTime` text /*Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.*/,
  `assets` text,
  `assetIndex` long,
  `mainClass` text,
  `minecraftArguments` text /*Legacy launcher argument template used by older version JSON files.*/,
  `minimumLauncherVersion` int,
);  /*Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.*/

-- --------------------------------------------------------------------------
-- Table structure for table `ArchivedMinecraftVersionInfoLibrary` generated from model 'ArchivedMinecraftVersionInfoLibrary'

CREATE TABLE IF NOT EXISTS `ArchivedMinecraftVersionInfoLibrary` (
  `archivedMinecraftVersionInfo` long NOT NULL
  `library` long NOT NULL
);


-- --------------------------------------------------------------------------
-- Table structure for table `AssetIndex` generated from model 'assetIndex'
-- Reference to the Minecraft asset index used by the version.
--

CREATE TABLE IF NOT EXISTS `AssetIndex` (
  `id` text PRIMARY KEY,
  `sha1` text,
  `size` long UNSIGNED,
  `totalSize` long UNSIGNED,
  `url` text
);  /*Reference to the Minecraft asset index used by the version.*/


-- --------------------------------------------------------------------------
-- Table structure for table `Library` generated from model 'library'
-- Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
--

CREATE TABLE IF NOT EXISTS `Library` (
  `name` text /*Maven-style coordinate of the library.*/,
  `downloads` blob,
  `natives` blob,
  `extract` blob,
);  /*Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.*/

-- --------------------------------------------------------------------------
-- Table structure for table `LibraryRules` generated from model 'LibraryRules'

CREATE TABLE IF NOT EXISTS `LibraryRules` (
  `library` long NOT NULL
  `rules` blob NOT NULL
);


-- --------------------------------------------------------------------------
-- Table structure for table `OldSnapshot` generated from model 'oldSnapshot'
--

CREATE TABLE IF NOT EXISTS `OldSnapshot` (
  `id` text NOT NULL PRIMARY KEY /*PrismLauncher&#39;s identifier for the Minecraft version.*/,
  `wiki` text NOT NULL /*Minecraft Wiki page for the version.*/,
  `url` text NOT NULL /*URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.*/,
  `sha1` text NOT NULL /*SHA-1 digest of the archived client JAR.*/,
  `size` long UNSIGNED NOT NULL /*Size of the archived client JAR in bytes.*/,
  `jar` text NOT NULL /*Direct URL of the archived Minecraft client JAR.*/
); 


-- --------------------------------------------------------------------------
-- Table structure for table `OldSnapshotsManifest` generated from model 'oldSnapshotsManifest'
--

CREATE TABLE IF NOT EXISTS `OldSnapshotsManifest` (
); 

-- --------------------------------------------------------------------------
-- Table structure for table `OldSnapshotsManifestOldSnapshot` generated from model 'OldSnapshotsManifestOldSnapshot'

CREATE TABLE IF NOT EXISTS `OldSnapshotsManifestOldSnapshot` (
  `oldSnapshotsManifest` long NOT NULL
  `oldSnapshot` long NOT NULL
);



--
-- Table structure for table `_db_version`
--
CREATE TABLE IF NOT EXISTS `_db_version` (
  `version`    LONG    DEFAULT 1
);
