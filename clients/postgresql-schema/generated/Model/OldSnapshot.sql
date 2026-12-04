--
-- "PrismLauncher Old Minecraft Snapshots"
-- Prepared SQL queries for 'OldSnapshot' definition.
-- Created using 'openapi-generator' ('postgresql-schema' generator)
-- (https://openapi-generator.tech/docs/generators/postgresql-schema)
--


--
-- SELECT template for table 'old_snapshot'
--
SELECT "id", wiki, url, sha1, "size", jar FROM old_snapshot WHERE 1=1;

--
-- INSERT template for table 'old_snapshot'
--
INSERT INTO old_snapshot ("id", wiki, url, sha1, "size", jar) VALUES (?, ?, ?, ?, ?, ?);

--
-- UPDATE template for table 'old_snapshot'
--
UPDATE old_snapshot SET "id" = ?, wiki = ?, url = ?, sha1 = ?, "size" = ?, jar = ? WHERE 1=2;

--
-- DELETE template for table 'old_snapshot'
--
DELETE FROM old_snapshot WHERE 1=2;

