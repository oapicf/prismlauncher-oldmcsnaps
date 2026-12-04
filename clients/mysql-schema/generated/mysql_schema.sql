/* SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO"; */
/* SET AUTOCOMMIT = 0; */
/* START TRANSACTION; */
/* SET time_zone = "+00:00"; */

-- --------------------------------------------------------

--
-- Table structure for table `ArchivedMinecraftVersionInfo` generated from model 'ArchivedMinecraftVersionInfo'
-- Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
--

CREATE TABLE IF NOT EXISTS `ArchivedMinecraftVersionInfo` (
  `id` TEXT DEFAULT NULL,
  `type` TEXT DEFAULT NULL,
  `time` TEXT DEFAULT NULL COMMENT 'Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.',
  `releaseTime` TEXT DEFAULT NULL COMMENT 'Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.',
  `assets` TEXT DEFAULT NULL,
  `assetIndex` TEXT DEFAULT NULL,
  `mainClass` TEXT DEFAULT NULL,
  `minecraftArguments` TEXT DEFAULT NULL COMMENT 'Legacy launcher argument template used by older version JSON files.',
  `minimumLauncherVersion` INT DEFAULT NULL,
  `libraries` JSON DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.';

--
-- Table structure for table `AssetIndex` generated from model 'AssetIndex'
-- Reference to the Minecraft asset index used by the version.
--

CREATE TABLE IF NOT EXISTS `AssetIndex` (
  `id` TEXT DEFAULT NULL,
  `sha1` TEXT DEFAULT NULL,
  `size` BIGINT DEFAULT NULL,
  `totalSize` BIGINT DEFAULT NULL,
  `url` TEXT DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Reference to the Minecraft asset index used by the version.';

--
-- Table structure for table `Library` generated from model 'Library'
-- Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
--

CREATE TABLE IF NOT EXISTS `Library` (
  `name` TEXT DEFAULT NULL COMMENT 'Maven-style coordinate of the library.',
  `downloads` JSON DEFAULT NULL,
  `natives` JSON DEFAULT NULL,
  `extract` JSON DEFAULT NULL,
  `rules` JSON DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.';

--
-- Table structure for table `OldSnapshot` generated from model 'OldSnapshot'
--

CREATE TABLE IF NOT EXISTS `OldSnapshot` (
  `id` TEXT NOT NULL COMMENT 'PrismLauncher&#39;s identifier for the Minecraft version.',
  `wiki` TEXT NOT NULL COMMENT 'Minecraft Wiki page for the version.',
  `url` TEXT NOT NULL COMMENT 'URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.',
  `sha1` TEXT NOT NULL COMMENT 'SHA-1 digest of the archived client JAR.',
  `size` BIGINT NOT NULL COMMENT 'Size of the archived client JAR in bytes.',
  `jar` TEXT NOT NULL COMMENT 'Direct URL of the archived Minecraft client JAR.'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Table structure for table `OldSnapshotsManifest` generated from model 'OldSnapshotsManifest'
--

CREATE TABLE IF NOT EXISTS `OldSnapshotsManifest` (
  `old_snapshots` JSON NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


