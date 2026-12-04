--
-- "PrismLauncher Old Minecraft Snapshots"
-- Prepared SQL queries for 'ArchivedMinecraftVersionInfo' definition.
-- Created using 'openapi-generator' ('postgresql-schema' generator)
-- (https://openapi-generator.tech/docs/generators/postgresql-schema)
--


--
-- SELECT template for table 'archived_minecraft_version_info'
--
SELECT "id", "type", "time", release_time, assets, asset_index, main_class, minecraft_arguments, minimum_launcher_version, libraries FROM archived_minecraft_version_info WHERE 1=1;

--
-- INSERT template for table 'archived_minecraft_version_info'
--
INSERT INTO archived_minecraft_version_info ("id", "type", "time", release_time, assets, asset_index, main_class, minecraft_arguments, minimum_launcher_version, libraries) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);

--
-- UPDATE template for table 'archived_minecraft_version_info'
--
UPDATE archived_minecraft_version_info SET "id" = ?, "type" = ?, "time" = ?, release_time = ?, assets = ?, asset_index = ?, main_class = ?, minecraft_arguments = ?, minimum_launcher_version = ?, libraries = ? WHERE 1=2;

--
-- DELETE template for table 'archived_minecraft_version_info'
--
DELETE FROM archived_minecraft_version_info WHERE 1=2;

