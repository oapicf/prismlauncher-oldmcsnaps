use async_trait::async_trait;
use axum::extract::*;
use axum_extra::extract::CookieJar;
use bytes::Bytes;
use headers::Host;
use http::Method;
use serde::{Deserialize, Serialize};

use crate::{models, types::*};

#[derive(Debug, PartialEq, Serialize, Deserialize)]
#[must_use]
#[allow(clippy::large_enum_variant)]
pub enum GetArchivedMinecraftVersionInfoResponse {
    /// Archived Minecraft version metadata
    Status200_ArchivedMinecraftVersionMetadata
    (models::ArchivedMinecraftVersionInfo)
    ,
    /// Archived version JSON not found
    Status404_ArchivedVersionJSONNotFound
}

#[derive(Debug, PartialEq, Serialize, Deserialize)]
#[must_use]
#[allow(clippy::large_enum_variant)]
pub enum GetOldMinecraftSnapshotsResponse {
    /// Old Minecraft snapshots manifest
    Status200_OldMinecraftSnapshotsManifest
    (models::OldSnapshotsManifest)
}




/// Default
#[async_trait]
#[allow(clippy::ptr_arg)]
pub trait Default<E: std::fmt::Debug + Send + Sync + 'static = ()>: super::ErrorHandler<E> {
    /// Get archived Minecraft version info.
    ///
    /// GetArchivedMinecraftVersionInfo - GET /download/Minecraft-JSONs/{versionJsonId}.json
    async fn get_archived_minecraft_version_info(
    &self,
    
    method: &Method,
    host: &Host,
    cookies: &CookieJar,
      path_params: &models::GetArchivedMinecraftVersionInfoPathParams,
    ) -> Result<GetArchivedMinecraftVersionInfoResponse, E>;

    /// Get old Minecraft snapshots manifest.
    ///
    /// GetOldMinecraftSnapshots - GET /PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json
    async fn get_old_minecraft_snapshots(
    &self,
    
    method: &Method,
    host: &Host,
    cookies: &CookieJar,
    ) -> Result<GetOldMinecraftSnapshotsResponse, E>;
}
