{-# LANGUAGE CPP #-}
{-# OPTIONS_GHC -fno-warn-unused-imports -fno-warn-unused-matches #-}

module Instances where

import PrismLauncherOldMinecraftSnapshots.Model
import PrismLauncherOldMinecraftSnapshots.Core

import qualified Data.Aeson as A
import qualified Data.ByteString.Lazy as BL
import qualified Data.HashMap.Strict as HM
import qualified Data.Set as Set
import qualified Data.Text as T
import qualified Data.Time as TI
import qualified Data.Vector as V
import Data.String (fromString)

import Control.Monad
import Data.Char (isSpace)
import Data.List (sort)
import Test.QuickCheck

import ApproxEq

instance Arbitrary T.Text where
  arbitrary = T.pack <$> arbitrary

instance Arbitrary TI.Day where
  arbitrary = TI.ModifiedJulianDay . (2000 +) <$> arbitrary
  shrink = (TI.ModifiedJulianDay <$>) . shrink . TI.toModifiedJulianDay

instance Arbitrary TI.UTCTime where
  arbitrary =
    TI.UTCTime <$> arbitrary <*> (TI.secondsToDiffTime <$> choose (0, 86401))

instance Arbitrary BL.ByteString where
    arbitrary = BL.pack <$> arbitrary
    shrink xs = BL.pack <$> shrink (BL.unpack xs)

instance Arbitrary ByteArray where
    arbitrary = ByteArray <$> arbitrary
    shrink (ByteArray xs) = ByteArray <$> shrink xs

instance Arbitrary Binary where
    arbitrary = Binary <$> arbitrary
    shrink (Binary xs) = Binary <$> shrink xs

instance Arbitrary DateTime where
    arbitrary = DateTime <$> arbitrary
    shrink (DateTime xs) = DateTime <$> shrink xs

instance Arbitrary Date where
    arbitrary = Date <$> arbitrary
    shrink (Date xs) = Date <$> shrink xs

#if MIN_VERSION_aeson(2,0,0)
#else
-- | A naive Arbitrary instance for A.Value:
instance Arbitrary A.Value where
  arbitrary = arbitraryValue
#endif

arbitraryValue :: Gen A.Value
arbitraryValue =
  frequency [(3, simpleTypes), (1, arrayTypes), (1, objectTypes)]
    where
      simpleTypes :: Gen A.Value
      simpleTypes =
        frequency
          [ (1, return A.Null)
          , (2, liftM A.Bool (arbitrary :: Gen Bool))
          , (2, liftM (A.Number . fromIntegral) (arbitrary :: Gen Int))
          , (2, liftM (A.String . T.pack) (arbitrary :: Gen String))
          ]
      mapF (k, v) = (fromString k, v)
      simpleAndArrays = frequency [(1, sized sizedArray), (4, simpleTypes)]
      arrayTypes = sized sizedArray
      objectTypes = sized sizedObject
      sizedArray n = liftM (A.Array . V.fromList) $ replicateM n simpleTypes
      sizedObject n =
        liftM (A.object . map mapF) $
        replicateM n $ (,) <$> (arbitrary :: Gen String) <*> simpleAndArrays

-- | Checks if a given list has no duplicates in _O(n log n)_.
hasNoDups
  :: (Ord a)
  => [a] -> Bool
hasNoDups = go Set.empty
  where
    go _ [] = True
    go s (x:xs)
      | s' <- Set.insert x s
      , Set.size s' > Set.size s = go s' xs
      | otherwise = False

instance ApproxEq TI.Day where
  (=~) = (==)

arbitraryReduced :: Arbitrary a => Int -> Gen a
arbitraryReduced n = resize (n `div` 2) arbitrary

arbitraryReducedMaybe :: Arbitrary a => Int -> Gen (Maybe a)
arbitraryReducedMaybe 0 = elements [Nothing]
arbitraryReducedMaybe n = arbitraryReduced n

arbitraryReducedMaybeValue :: Int -> Gen (Maybe A.Value)
arbitraryReducedMaybeValue 0 = elements [Nothing]
arbitraryReducedMaybeValue n = do
  generated <- arbitraryReduced n
  if generated == Just A.Null
    then return Nothing
    else return generated

-- * Models

instance Arbitrary ArchivedMinecraftVersionInfo where
  arbitrary = sized genArchivedMinecraftVersionInfo

genArchivedMinecraftVersionInfo :: Int -> Gen ArchivedMinecraftVersionInfo
genArchivedMinecraftVersionInfo n =
  ArchivedMinecraftVersionInfo
    <$> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoId :: Maybe Text
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoType :: Maybe Text
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoTime :: Maybe Text
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoReleaseTime :: Maybe Text
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoAssets :: Maybe Text
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoAssetIndex :: Maybe AssetIndex
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoMainClass :: Maybe Text
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoMinecraftArguments :: Maybe Text
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoMinimumLauncherVersion :: Maybe Int
    <*> arbitraryReducedMaybe n -- archivedMinecraftVersionInfoLibraries :: Maybe [Library]
  
instance Arbitrary AssetIndex where
  arbitrary = sized genAssetIndex

genAssetIndex :: Int -> Gen AssetIndex
genAssetIndex n =
  AssetIndex
    <$> arbitraryReducedMaybe n -- assetIndexId :: Maybe Text
    <*> arbitraryReducedMaybe n -- assetIndexSha1 :: Maybe Text
    <*> arbitraryReducedMaybe n -- assetIndexSize :: Maybe Integer
    <*> arbitraryReducedMaybe n -- assetIndexTotalSize :: Maybe Integer
    <*> arbitraryReducedMaybe n -- assetIndexUrl :: Maybe Text
  
instance Arbitrary Library where
  arbitrary = sized genLibrary

genLibrary :: Int -> Gen Library
genLibrary n =
  Library
    <$> arbitraryReducedMaybe n -- libraryName :: Maybe Text
    <*> arbitraryReducedMaybe n -- libraryDownloads :: Maybe (Map.Map String AnyType)
    <*> arbitraryReducedMaybe n -- libraryNatives :: Maybe (Map.Map String Text)
    <*> arbitraryReducedMaybe n -- libraryExtract :: Maybe (Map.Map String AnyType)
    <*> arbitraryReducedMaybe n -- libraryRules :: Maybe [(Map.Map String AnyType)]
  
instance Arbitrary OldSnapshot where
  arbitrary = sized genOldSnapshot

genOldSnapshot :: Int -> Gen OldSnapshot
genOldSnapshot n =
  OldSnapshot
    <$> arbitrary -- oldSnapshotId :: Text
    <*> arbitrary -- oldSnapshotWiki :: Text
    <*> arbitrary -- oldSnapshotUrl :: Text
    <*> arbitrary -- oldSnapshotSha1 :: Text
    <*> arbitrary -- oldSnapshotSize :: Integer
    <*> arbitrary -- oldSnapshotJar :: Text
  
instance Arbitrary OldSnapshotsManifest where
  arbitrary = sized genOldSnapshotsManifest

genOldSnapshotsManifest :: Int -> Gen OldSnapshotsManifest
genOldSnapshotsManifest n =
  OldSnapshotsManifest
    <$> arbitraryReduced n -- oldSnapshotsManifestOldSnapshots :: [OldSnapshot]
  



