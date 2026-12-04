--
-- "PrismLauncher Old Minecraft Snapshots"
-- Prepared SQL queries for 'Library' definition.
-- Created using 'openapi-generator' ('postgresql-schema' generator)
-- (https://openapi-generator.tech/docs/generators/postgresql-schema)
--


--
-- SELECT template for table 'library'
--
SELECT "name", downloads, natives, "extract", rules FROM "library" WHERE 1=1;

--
-- INSERT template for table 'library'
--
INSERT INTO "library" ("name", downloads, natives, "extract", rules) VALUES (?, ?, ?, ?, ?);

--
-- UPDATE template for table 'library'
--
UPDATE "library" SET "name" = ?, downloads = ?, natives = ?, "extract" = ?, rules = ? WHERE 1=2;

--
-- DELETE template for table 'library'
--
DELETE FROM "library" WHERE 1=2;

