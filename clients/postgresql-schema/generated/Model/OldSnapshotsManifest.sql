--
-- "PrismLauncher Old Minecraft Snapshots"
-- Prepared SQL queries for 'OldSnapshotsManifest' definition.
-- Created using 'openapi-generator' ('postgresql-schema' generator)
-- (https://openapi-generator.tech/docs/generators/postgresql-schema)
--


--
-- SELECT template for table 'old_snapshots_manifest'
--
SELECT old_snapshots FROM old_snapshots_manifest WHERE 1=1;

--
-- INSERT template for table 'old_snapshots_manifest'
--
INSERT INTO old_snapshots_manifest (old_snapshots) VALUES (?);

--
-- UPDATE template for table 'old_snapshots_manifest'
--
UPDATE old_snapshots_manifest SET old_snapshots = ? WHERE 1=2;

--
-- DELETE template for table 'old_snapshots_manifest'
--
DELETE FROM old_snapshots_manifest WHERE 1=2;

