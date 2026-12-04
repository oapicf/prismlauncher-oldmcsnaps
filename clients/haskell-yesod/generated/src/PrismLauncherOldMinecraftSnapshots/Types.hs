{-# LANGUAGE GeneralizedNewtypeDeriving #-}
{-# LANGUAGE DeriveGeneric              #-}
{-# LANGUAGE NoImplicitPrelude          #-}
{-# OPTIONS_GHC -fno-warn-unused-binds -fno-warn-unused-imports #-}

module PrismLauncherOldMinecraftSnapshots.Types (
  ArchivedMinecraftVersionInfo (..),
  AssetIndex (..),
  Library (..),
  OldSnapshot (..),
  OldSnapshotsManifest (..),
  ) where

import ClassyPrelude.Yesod
import Data.Foldable (foldl)
import qualified Data.List as List
import Data.Maybe (fromMaybe)
import Data.Aeson (Value, FromJSON(..), ToJSON(..), genericToJSON, genericParseJSON)
import Data.Aeson.Types (Options(..), defaultOptions)
import qualified Data.Char as Char
import qualified Data.Text as T
import qualified Data.Map as Map
import GHC.Generics (Generic)


-- | Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
newtype ArchivedMinecraftVersionInfo = ArchivedMinecraftVersionInfo { unArchivedMinecraftVersionInfo :: (Map.Map Text Value) }
  deriving (Show, Eq, FromJSON, ToJSON, Generic)

-- | Reference to the Minecraft asset index used by the version.
newtype AssetIndex = AssetIndex { unAssetIndex :: (Map.Map Text Value) }
  deriving (Show, Eq, FromJSON, ToJSON, Generic)

-- | Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
newtype Library = Library { unLibrary :: (Map.Map Text Value) }
  deriving (Show, Eq, FromJSON, ToJSON, Generic)

-- | 
data OldSnapshot = OldSnapshot
  { oldSnapshotId :: Text -- ^ PrismLauncher's identifier for the Minecraft version.
  , oldSnapshotWiki :: Text -- ^ Minecraft Wiki page for the version.
  , oldSnapshotUrl :: Text -- ^ URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
  , oldSnapshotSha1 :: Text -- ^ SHA-1 digest of the archived client JAR.
  , oldSnapshotSize :: Int64 -- ^ Size of the archived client JAR in bytes.
  , oldSnapshotJar :: Text -- ^ Direct URL of the archived Minecraft client JAR.
  } deriving (Show, Eq, Generic)

instance FromJSON OldSnapshot where
  parseJSON = genericParseJSON optionsOldSnapshot
instance ToJSON OldSnapshot where
  toJSON = genericToJSON optionsOldSnapshot

optionsOldSnapshot :: Options
optionsOldSnapshot =
  defaultOptions
    { omitNothingFields  = True
    , fieldLabelModifier = \s -> fromMaybe ("did not find JSON field name for " ++ show s) $ List.lookup s table
    }
  where
    table =
      [ ("oldSnapshotId", "id")
      , ("oldSnapshotWiki", "wiki")
      , ("oldSnapshotUrl", "url")
      , ("oldSnapshotSha1", "sha1")
      , ("oldSnapshotSize", "size")
      , ("oldSnapshotJar", "jar")
      ]


-- | 
data OldSnapshotsManifest = OldSnapshotsManifest
  { oldSnapshotsManifestOldUnderscoresnapshots :: [OldSnapshot] -- ^ 
  } deriving (Show, Eq, Generic)

instance FromJSON OldSnapshotsManifest where
  parseJSON = genericParseJSON optionsOldSnapshotsManifest
instance ToJSON OldSnapshotsManifest where
  toJSON = genericToJSON optionsOldSnapshotsManifest

optionsOldSnapshotsManifest :: Options
optionsOldSnapshotsManifest =
  defaultOptions
    { omitNothingFields  = True
    , fieldLabelModifier = \s -> fromMaybe ("did not find JSON field name for " ++ show s) $ List.lookup s table
    }
  where
    table =
      [ ("oldSnapshotsManifestOldUnderscoresnapshots", "old_snapshots")
      ]

