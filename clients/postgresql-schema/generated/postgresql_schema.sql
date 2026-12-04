--
-- Schema objects for PostgreSQL
-- "PrismLauncher Old Minecraft Snapshots"
-- Created using 'openapi-generator' ('postgresql-schema' generator)
-- (https://openapi-generator.tech/docs/generators/postgresql-schema)
--

--
-- DROP OBJECTS
-- (remove comment prefix to start using DROP commands)
--
-- TABLES
--
-- DROP TABLE IF EXISTS archived_minecraft_version_info;
-- DROP TABLE IF EXISTS asset_index;
-- DROP TABLE IF EXISTS "library";
-- DROP TABLE IF EXISTS old_snapshot;
-- DROP TABLE IF EXISTS old_snapshots_manifest;

--
-- TYPES
--


--
-- CREATE OBJECTS
--
-- TYPES
--

--
-- TABLES
--
--
-- Table 'archived_minecraft_version_info' generated from model 'ArchivedMinecraftVersionInfo'
-- Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
--
CREATE TABLE IF NOT EXISTS archived_minecraft_version_info (
    "id" TEXT DEFAULT NULL,
    "type" TEXT DEFAULT NULL,
    "time" TEXT DEFAULT NULL,
    release_time TEXT DEFAULT NULL,
    assets TEXT DEFAULT NULL,
    asset_index TEXT DEFAULT NULL,
    main_class TEXT DEFAULT NULL,
    minecraft_arguments TEXT DEFAULT NULL,
    minimum_launcher_version INTEGER DEFAULT NULL,
    libraries JSON DEFAULT NULL
);
COMMENT ON TABLE archived_minecraft_version_info IS 'Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.. Original model name - ArchivedMinecraftVersionInfo.';
COMMENT ON COLUMN archived_minecraft_version_info."time" IS 'Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.';
COMMENT ON COLUMN archived_minecraft_version_info.release_time IS 'Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.. Original param name - releaseTime.';
COMMENT ON COLUMN archived_minecraft_version_info.asset_index IS 'Original param name - assetIndex.';
COMMENT ON COLUMN archived_minecraft_version_info.main_class IS 'Original param name - mainClass.';
COMMENT ON COLUMN archived_minecraft_version_info.minecraft_arguments IS 'Legacy launcher argument template used by older version JSON files.. Original param name - minecraftArguments.';
COMMENT ON COLUMN archived_minecraft_version_info.minimum_launcher_version IS 'Original param name - minimumLauncherVersion.';

--
-- Table 'asset_index' generated from model 'AssetIndex'
-- Reference to the Minecraft asset index used by the version.
--
CREATE TABLE IF NOT EXISTS asset_index (
    "id" TEXT DEFAULT NULL,
    sha1 TEXT DEFAULT NULL,
    "size" BIGINT DEFAULT NULL,
    total_size BIGINT DEFAULT NULL,
    url TEXT DEFAULT NULL
);
COMMENT ON TABLE asset_index IS 'Reference to the Minecraft asset index used by the version.. Original model name - AssetIndex.';
COMMENT ON COLUMN asset_index.total_size IS 'Original param name - totalSize.';

--
-- Table 'library' generated from model 'Library'
-- Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
--
CREATE TABLE IF NOT EXISTS "library" (
    "name" TEXT DEFAULT NULL,
    downloads JSON DEFAULT NULL,
    natives JSON DEFAULT NULL,
    "extract" JSON DEFAULT NULL,
    rules JSON DEFAULT NULL
);
COMMENT ON TABLE "library" IS 'Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.. Original model name - Library.';
COMMENT ON COLUMN "library"."name" IS 'Maven-style coordinate of the library.';

--
-- Table 'old_snapshot' generated from model 'OldSnapshot'
--
CREATE TABLE IF NOT EXISTS old_snapshot (
    "id" TEXT NOT NULL,
    wiki TEXT NOT NULL,
    url TEXT NOT NULL,
    sha1 TEXT NOT NULL,
    "size" BIGINT NOT NULL,
    jar TEXT NOT NULL
);
COMMENT ON TABLE old_snapshot IS 'Original model name - OldSnapshot.';
COMMENT ON COLUMN old_snapshot."id" IS 'PrismLauncher&#39;s identifier for the Minecraft version.';
COMMENT ON COLUMN old_snapshot.wiki IS 'Minecraft Wiki page for the version.';
COMMENT ON COLUMN old_snapshot.url IS 'URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from &#x60;id&#x60;.';
COMMENT ON COLUMN old_snapshot.sha1 IS 'SHA-1 digest of the archived client JAR.';
COMMENT ON COLUMN old_snapshot."size" IS 'Size of the archived client JAR in bytes.';
COMMENT ON COLUMN old_snapshot.jar IS 'Direct URL of the archived Minecraft client JAR.';

--
-- Table 'old_snapshots_manifest' generated from model 'OldSnapshotsManifest'
--
CREATE TABLE IF NOT EXISTS old_snapshots_manifest (
    old_snapshots JSON NOT NULL
);
COMMENT ON TABLE old_snapshots_manifest IS 'Original model name - OldSnapshotsManifest.';

