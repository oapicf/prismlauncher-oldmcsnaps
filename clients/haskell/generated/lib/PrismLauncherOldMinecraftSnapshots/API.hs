{-# LANGUAGE DataKinds                  #-}
{-# LANGUAGE DeriveDataTypeable         #-}
{-# LANGUAGE DeriveGeneric              #-}
{-# LANGUAGE DeriveTraversable          #-}
{-# LANGUAGE FlexibleContexts           #-}
{-# LANGUAGE FlexibleInstances          #-}
{-# LANGUAGE GeneralizedNewtypeDeriving #-}
{-# LANGUAGE OverloadedStrings          #-}
{-# LANGUAGE RecordWildCards            #-}
{-# LANGUAGE TypeFamilies               #-}
{-# LANGUAGE TypeOperators              #-}
{-# LANGUAGE ViewPatterns               #-}
{-# OPTIONS_GHC
-fno-warn-unused-binds -fno-warn-unused-imports -freduction-depth=328 #-}

module PrismLauncherOldMinecraftSnapshots.API
  ( -- * Client and Server
    Config(..)
  , PrismLauncherOldMinecraftSnapshotsBackend(..)
  , createPrismLauncherOldMinecraftSnapshotsClient
  , runPrismLauncherOldMinecraftSnapshotsServer
  , runPrismLauncherOldMinecraftSnapshotsMiddlewareServer
  , runPrismLauncherOldMinecraftSnapshotsClient
  , runPrismLauncherOldMinecraftSnapshotsClientWithManager
  , callPrismLauncherOldMinecraftSnapshots
  , PrismLauncherOldMinecraftSnapshotsClient
  , PrismLauncherOldMinecraftSnapshotsClientError(..)
  -- ** Servant
  , PrismLauncherOldMinecraftSnapshotsAPI
  -- ** Plain WAI Application
  , serverWaiApplicationPrismLauncherOldMinecraftSnapshots
  ) where

import           PrismLauncherOldMinecraftSnapshots.Types

import           Control.Monad.Catch                (Exception, MonadThrow, throwM)
import           Control.Monad.Except               (ExceptT, runExceptT)
import           Control.Monad.IO.Class
import           Control.Monad.Trans.Reader         (ReaderT (..))
import           Data.Aeson                         (Value)
import qualified Data.Aeson                         as Aeson
import qualified Data.ByteString.Lazy               as BSL
import           Data.Coerce                        (coerce)
import           Data.Data                          (Data)
import           Data.Function                      ((&))
import qualified Data.Map                           as Map
import           Data.Monoid                        ((<>))
import           Data.Proxy                         (Proxy (..))
import           Data.Set                           (Set)
import           Data.Text                          (Text)
import qualified Data.Text                          as T
import qualified Data.Text.Encoding                 as T
import           Data.Time
import           Data.UUID                          (UUID)
import           GHC.Exts                           (IsString (..))
import           GHC.Generics                       (Generic)
import           Network.HTTP.Client                (Manager, newManager)
import           Network.HTTP.Client.TLS            (tlsManagerSettings)
import           Network.HTTP.Types.Method          (methodOptions)
import           Network.Wai                        (Middleware)
import qualified Network.Wai.Handler.Warp           as Warp
import           Servant                            (ServerError, serveWithContextT)
import           Servant.API                        hiding (addHeader)
import           Servant.API.Verbs                  (StdMethod (..), Verb)
import           Servant.Client                     (ClientEnv, Scheme (Http), ClientError, client,
                                                     mkClientEnv, parseBaseUrl)
import           Servant.Client.Core                (baseUrlPort, baseUrlHost)
import           Servant.Client.Internal.HttpClient (ClientM (..))
import           Servant.Server                     (Handler (..), Application, Context (EmptyContext))
import           Servant.Server.StaticFiles         (serveDirectoryFileServer)
import           Web.FormUrlEncoded
import           Web.HttpApiData




-- | List of elements parsed from a query.
newtype QueryList (p :: CollectionFormat) a = QueryList
  { fromQueryList :: [a]
  } deriving (Functor, Applicative, Monad, Foldable, Traversable)

-- | Formats in which a list can be encoded into a HTTP path.
data CollectionFormat
  = CommaSeparated -- ^ CSV format for multiple parameters.
  | SpaceSeparated -- ^ Also called "SSV"
  | TabSeparated -- ^ Also called "TSV"
  | PipeSeparated -- ^ `value1|value2|value2`
  | MultiParamArray -- ^ Using multiple GET parameters, e.g. `foo=bar&foo=baz`. Only for GET params.

instance FromHttpApiData a => FromHttpApiData (QueryList 'CommaSeparated a) where
  parseQueryParam = parseSeparatedQueryList ','

instance FromHttpApiData a => FromHttpApiData (QueryList 'TabSeparated a) where
  parseQueryParam = parseSeparatedQueryList '\t'

instance FromHttpApiData a => FromHttpApiData (QueryList 'SpaceSeparated a) where
  parseQueryParam = parseSeparatedQueryList ' '

instance FromHttpApiData a => FromHttpApiData (QueryList 'PipeSeparated a) where
  parseQueryParam = parseSeparatedQueryList '|'

instance FromHttpApiData a => FromHttpApiData (QueryList 'MultiParamArray a) where
  parseQueryParam = error "unimplemented FromHttpApiData for MultiParamArray collection format"

parseSeparatedQueryList :: FromHttpApiData a => Char -> Text -> Either Text (QueryList p a)
parseSeparatedQueryList char = fmap QueryList . mapM parseQueryParam . T.split (== char)

instance ToHttpApiData a => ToHttpApiData (QueryList 'CommaSeparated a) where
  toQueryParam = formatSeparatedQueryList ','

instance ToHttpApiData a => ToHttpApiData (QueryList 'TabSeparated a) where
  toQueryParam = formatSeparatedQueryList '\t'

instance ToHttpApiData a => ToHttpApiData (QueryList 'SpaceSeparated a) where
  toQueryParam = formatSeparatedQueryList ' '

instance ToHttpApiData a => ToHttpApiData (QueryList 'PipeSeparated a) where
  toQueryParam = formatSeparatedQueryList '|'

instance ToHttpApiData a => ToHttpApiData (QueryList 'MultiParamArray a) where
  toQueryParam = error "unimplemented ToHttpApiData for MultiParamArray collection format"

formatSeparatedQueryList :: ToHttpApiData a => Char ->  QueryList p a -> Text
formatSeparatedQueryList char = T.intercalate (T.singleton char) . map toQueryParam . fromQueryList

newtype JSONQueryParam a = JSONQueryParam
  { fromJsonQueryParam :: a
  } deriving (Functor, Foldable, Traversable)

instance Aeson.ToJSON a => ToHttpApiData (JSONQueryParam a) where
  toQueryParam = T.decodeUtf8 . BSL.toStrict . Aeson.encode . fromJsonQueryParam

instance Aeson.FromJSON a => FromHttpApiData (JSONQueryParam a) where
  parseQueryParam = either (Left . T.pack) (Right . JSONQueryParam) . Aeson.eitherDecodeStrict . T.encodeUtf8


-- | Servant type-level API, generated from the OpenAPI spec for PrismLauncherOldMinecraftSnapshots.
type PrismLauncherOldMinecraftSnapshotsAPI
    =    "download" :> "Minecraft-JSONs" :> "{versionJsonId}.json" :> Verb 'GET 200 '[JSON] ArchivedMinecraftVersionInfo -- 'getArchivedMinecraftVersionInfo' route
    :<|> "PrismLauncher" :> "meta" :> "main" :> "meta" :> "common" :> "mojang-minecraft-old-snapshots.json" :> Verb 'GET 200 '[JSON] OldSnapshotsManifest -- 'getOldMinecraftSnapshots' route
    :<|> Raw


-- | Server or client configuration, specifying the host and port to query or serve on.
data Config = Config
  { configUrl :: String  -- ^ scheme://hostname:port/path, e.g. "http://localhost:8080/"
  } deriving (Eq, Ord, Show, Read)


-- | Custom exception type for our errors.
newtype PrismLauncherOldMinecraftSnapshotsClientError = PrismLauncherOldMinecraftSnapshotsClientError ClientError
  deriving (Show, Exception)
-- | Configuration, specifying the full url of the service.


-- | Backend for PrismLauncherOldMinecraftSnapshots.
-- The backend can be used both for the client and the server. The client generated from the PrismLauncherOldMinecraftSnapshots OpenAPI spec
-- is a backend that executes actions by sending HTTP requests (see @createPrismLauncherOldMinecraftSnapshotsClient@). Alternatively, provided
-- a backend, the API can be served using @runPrismLauncherOldMinecraftSnapshotsMiddlewareServer@.
data PrismLauncherOldMinecraftSnapshotsBackend m = PrismLauncherOldMinecraftSnapshotsBackend
  { getArchivedMinecraftVersionInfo :: m ArchivedMinecraftVersionInfo{- ^ Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical. -}
  , getOldMinecraftSnapshots :: m OldSnapshotsManifest{- ^ Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL. -}
  }


newtype PrismLauncherOldMinecraftSnapshotsClient a = PrismLauncherOldMinecraftSnapshotsClient
  { runClient :: ClientEnv -> ExceptT ClientError IO a
  } deriving Functor

instance Applicative PrismLauncherOldMinecraftSnapshotsClient where
  pure x = PrismLauncherOldMinecraftSnapshotsClient (\_ -> pure x)
  (PrismLauncherOldMinecraftSnapshotsClient f) <*> (PrismLauncherOldMinecraftSnapshotsClient x) =
    PrismLauncherOldMinecraftSnapshotsClient (\env -> f env <*> x env)

instance Monad PrismLauncherOldMinecraftSnapshotsClient where
  (PrismLauncherOldMinecraftSnapshotsClient a) >>= f =
    PrismLauncherOldMinecraftSnapshotsClient (\env -> do
      value <- a env
      runClient (f value) env)

instance MonadIO PrismLauncherOldMinecraftSnapshotsClient where
  liftIO io = PrismLauncherOldMinecraftSnapshotsClient (\_ -> liftIO io)

createPrismLauncherOldMinecraftSnapshotsClient :: PrismLauncherOldMinecraftSnapshotsBackend PrismLauncherOldMinecraftSnapshotsClient
createPrismLauncherOldMinecraftSnapshotsClient = PrismLauncherOldMinecraftSnapshotsBackend{..}
  where
    ((coerce -> getArchivedMinecraftVersionInfo) :<|>
     (coerce -> getOldMinecraftSnapshots) :<|>
     _) = client (Proxy :: Proxy PrismLauncherOldMinecraftSnapshotsAPI)

-- | Run requests in the PrismLauncherOldMinecraftSnapshotsClient monad.
runPrismLauncherOldMinecraftSnapshotsClient :: Config -> PrismLauncherOldMinecraftSnapshotsClient a -> ExceptT ClientError IO a
runPrismLauncherOldMinecraftSnapshotsClient clientConfig cl = do
  manager <- liftIO $ newManager tlsManagerSettings
  runPrismLauncherOldMinecraftSnapshotsClientWithManager manager clientConfig cl

-- | Run requests in the PrismLauncherOldMinecraftSnapshotsClient monad using a custom manager.
runPrismLauncherOldMinecraftSnapshotsClientWithManager :: Manager -> Config -> PrismLauncherOldMinecraftSnapshotsClient a -> ExceptT ClientError IO a
runPrismLauncherOldMinecraftSnapshotsClientWithManager manager Config{..} cl = do
  url <- parseBaseUrl configUrl
  runClient cl $ mkClientEnv manager url

-- | Like @runClient@, but returns the response or throws
--   a PrismLauncherOldMinecraftSnapshotsClientError
callPrismLauncherOldMinecraftSnapshots
  :: (MonadIO m, MonadThrow m)
  => ClientEnv -> PrismLauncherOldMinecraftSnapshotsClient a -> m a
callPrismLauncherOldMinecraftSnapshots env f = do
  res <- liftIO $ runExceptT $ runClient f env
  case res of
    Left err       -> throwM (PrismLauncherOldMinecraftSnapshotsClientError err)
    Right response -> pure response


requestMiddlewareId :: Application -> Application
requestMiddlewareId a = a

-- | Run the PrismLauncherOldMinecraftSnapshots server at the provided host and port.
runPrismLauncherOldMinecraftSnapshotsServer
  :: (MonadIO m, MonadThrow m)
  => Config -> PrismLauncherOldMinecraftSnapshotsBackend (ExceptT ServerError IO) -> m ()
runPrismLauncherOldMinecraftSnapshotsServer config backend = runPrismLauncherOldMinecraftSnapshotsMiddlewareServer config requestMiddlewareId backend

-- | Run the PrismLauncherOldMinecraftSnapshots server at the provided host and port.
runPrismLauncherOldMinecraftSnapshotsMiddlewareServer
  :: (MonadIO m, MonadThrow m)
  => Config -> Middleware -> PrismLauncherOldMinecraftSnapshotsBackend (ExceptT ServerError IO) -> m ()
runPrismLauncherOldMinecraftSnapshotsMiddlewareServer Config{..} middleware backend = do
  url <- parseBaseUrl configUrl
  let warpSettings = Warp.defaultSettings
        & Warp.setPort (baseUrlPort url)
        & Warp.setHost (fromString $ baseUrlHost url)
  liftIO $ Warp.runSettings warpSettings $ middleware $ serverWaiApplicationPrismLauncherOldMinecraftSnapshots backend

-- | Plain "Network.Wai" Application for the PrismLauncherOldMinecraftSnapshots server.
--
-- Can be used to implement e.g. tests that call the API without a full webserver.
serverWaiApplicationPrismLauncherOldMinecraftSnapshots :: PrismLauncherOldMinecraftSnapshotsBackend (ExceptT ServerError IO) -> Application
serverWaiApplicationPrismLauncherOldMinecraftSnapshots backend = serveWithContextT (Proxy :: Proxy PrismLauncherOldMinecraftSnapshotsAPI) context id (serverFromBackend backend)
  where
    context = serverContext
    serverFromBackend PrismLauncherOldMinecraftSnapshotsBackend{..} =
      (coerce getArchivedMinecraftVersionInfo :<|>
       coerce getOldMinecraftSnapshots :<|>
       serveDirectoryFileServer "static")


serverContext :: Context ('[])
serverContext = EmptyContext
