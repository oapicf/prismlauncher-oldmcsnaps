{-# LANGUAGE NoImplicitPrelude #-}
{-# LANGUAGE OverloadedStrings #-}
module Handler.DefaultSpec (spec) where

import           TestImport


spec :: Spec
spec = withApp $ do

    describe "getDownloadMinecraftJSONs{VersionJsonId}JsonR" $
        it "returns 501 Not Implemented" $ do
            get $ DownloadMinecraftJSONs{VersionJsonId}JsonR "b1.9-pre3"
            statusIs 501

    describe "getPrismLauncherMetaMainMetaCommonMojangMinecraftOldSnapshotsJsonR" $
        it "returns 501 Not Implemented" $ do
            get PrismLauncherMetaMainMetaCommonMojangMinecraftOldSnapshotsJsonR
            statusIs 501
