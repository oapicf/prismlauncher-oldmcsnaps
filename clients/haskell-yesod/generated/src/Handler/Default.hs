{-# LANGUAGE NoImplicitPrelude #-}
{-# OPTIONS_GHC -fno-warn-unused-matches #-}
module Handler.Default where

import           Import


-- | Get archived Minecraft version info
--
-- Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.
-- operationId: getArchivedMinecraftVersionInfo
getDownloadMinecraftJSONs{VersionJsonId}JsonR :: Text -- ^ Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
                                              -> Handler Value
getDownloadMinecraftJSONs{VersionJsonId}JsonR versionJsonId = notImplemented

-- | Get old Minecraft snapshots manifest
--
-- Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
-- operationId: getOldMinecraftSnapshots
getPrismLauncherMetaMainMetaCommonMojangMinecraftOldSnapshotsJsonR :: Handler Value
getPrismLauncherMetaMainMetaCommonMojangMinecraftOldSnapshotsJsonR = notImplemented
