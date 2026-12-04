--
-- PrismLauncher Old Minecraft Snapshots.
-- Prepared SQL queries for 'AssetIndex' definition.
--


--
-- SELECT template for table `AssetIndex`
--
SELECT `id`, `sha1`, `size`, `totalSize`, `url` FROM `AssetIndex` WHERE 1;

--
-- INSERT template for table `AssetIndex`
--
INSERT INTO `AssetIndex`(`id`, `sha1`, `size`, `totalSize`, `url`) VALUES (?, ?, ?, ?, ?);

--
-- UPDATE template for table `AssetIndex`
--
UPDATE `AssetIndex` SET `id` = ?, `sha1` = ?, `size` = ?, `totalSize` = ?, `url` = ? WHERE 1;

--
-- DELETE template for table `AssetIndex`
--
DELETE FROM `AssetIndex` WHERE 0;

