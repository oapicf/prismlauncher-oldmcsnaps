--
-- PrismLauncher Old Minecraft Snapshots.
-- Prepared SQL queries for 'OldSnapshotsManifest' definition.
--


--
-- SELECT template for table `OldSnapshotsManifest`
--
SELECT `old_snapshots` FROM `OldSnapshotsManifest` WHERE 1;

--
-- INSERT template for table `OldSnapshotsManifest`
--
INSERT INTO `OldSnapshotsManifest`(`old_snapshots`) VALUES (?);

--
-- UPDATE template for table `OldSnapshotsManifest`
--
UPDATE `OldSnapshotsManifest` SET `old_snapshots` = ? WHERE 1;

--
-- DELETE template for table `OldSnapshotsManifest`
--
DELETE FROM `OldSnapshotsManifest` WHERE 0;

