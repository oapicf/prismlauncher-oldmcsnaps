--
-- PrismLauncher Old Minecraft Snapshots.
-- Prepared SQL queries for 'OldSnapshot' definition.
--


--
-- SELECT template for table `OldSnapshot`
--
SELECT `id`, `wiki`, `url`, `sha1`, `size`, `jar` FROM `OldSnapshot` WHERE 1;

--
-- INSERT template for table `OldSnapshot`
--
INSERT INTO `OldSnapshot`(`id`, `wiki`, `url`, `sha1`, `size`, `jar`) VALUES (?, ?, ?, ?, ?, ?);

--
-- UPDATE template for table `OldSnapshot`
--
UPDATE `OldSnapshot` SET `id` = ?, `wiki` = ?, `url` = ?, `sha1` = ?, `size` = ?, `jar` = ? WHERE 1;

--
-- DELETE template for table `OldSnapshot`
--
DELETE FROM `OldSnapshot` WHERE 0;

