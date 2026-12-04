--
-- PrismLauncher Old Minecraft Snapshots.
-- Prepared SQL queries for 'ArchivedMinecraftVersionInfo' definition.
--


--
-- SELECT template for table `ArchivedMinecraftVersionInfo`
--
SELECT `id`, `type`, `time`, `releaseTime`, `assets`, `assetIndex`, `mainClass`, `minecraftArguments`, `minimumLauncherVersion`, `libraries` FROM `ArchivedMinecraftVersionInfo` WHERE 1;

--
-- INSERT template for table `ArchivedMinecraftVersionInfo`
--
INSERT INTO `ArchivedMinecraftVersionInfo`(`id`, `type`, `time`, `releaseTime`, `assets`, `assetIndex`, `mainClass`, `minecraftArguments`, `minimumLauncherVersion`, `libraries`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);

--
-- UPDATE template for table `ArchivedMinecraftVersionInfo`
--
UPDATE `ArchivedMinecraftVersionInfo` SET `id` = ?, `type` = ?, `time` = ?, `releaseTime` = ?, `assets` = ?, `assetIndex` = ?, `mainClass` = ?, `minecraftArguments` = ?, `minimumLauncherVersion` = ?, `libraries` = ? WHERE 1;

--
-- DELETE template for table `ArchivedMinecraftVersionInfo`
--
DELETE FROM `ArchivedMinecraftVersionInfo` WHERE 0;

