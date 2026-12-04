--
-- PrismLauncher Old Minecraft Snapshots.
-- Prepared SQL queries for 'Library' definition.
--


--
-- SELECT template for table `Library`
--
SELECT `name`, `downloads`, `natives`, `extract`, `rules` FROM `Library` WHERE 1;

--
-- INSERT template for table `Library`
--
INSERT INTO `Library`(`name`, `downloads`, `natives`, `extract`, `rules`) VALUES (?, ?, ?, ?, ?);

--
-- UPDATE template for table `Library`
--
UPDATE `Library` SET `name` = ?, `downloads` = ?, `natives` = ?, `extract` = ?, `rules` = ? WHERE 1;

--
-- DELETE template for table `Library`
--
DELETE FROM `Library` WHERE 0;

