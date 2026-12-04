--
-- "PrismLauncher Old Minecraft Snapshots"
-- Prepared SQL queries for 'AssetIndex' definition.
-- Created using 'openapi-generator' ('postgresql-schema' generator)
-- (https://openapi-generator.tech/docs/generators/postgresql-schema)
--


--
-- SELECT template for table 'asset_index'
--
SELECT "id", sha1, "size", total_size, url FROM asset_index WHERE 1=1;

--
-- INSERT template for table 'asset_index'
--
INSERT INTO asset_index ("id", sha1, "size", total_size, url) VALUES (?, ?, ?, ?, ?);

--
-- UPDATE template for table 'asset_index'
--
UPDATE asset_index SET "id" = ?, sha1 = ?, "size" = ?, total_size = ?, url = ? WHERE 1=2;

--
-- DELETE template for table 'asset_index'
--
DELETE FROM asset_index WHERE 1=2;

