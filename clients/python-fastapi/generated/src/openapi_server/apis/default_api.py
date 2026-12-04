# coding: utf-8

from typing import Dict, List  # noqa: F401
import importlib
import pkgutil

from openapi_server.apis.default_api_base import BaseDefaultApi
import openapi_server.impl

from fastapi import (  # noqa: F401
    APIRouter,
    Body,
    Cookie,
    Depends,
    Form,
    Header,
    HTTPException,
    Path,
    Query,
    Response,
    Security,
    status,
)

from pydantic import Field
from typing import Any
from typing_extensions import Annotated
from openapi_server.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo
from openapi_server.models.old_snapshots_manifest import OldSnapshotsManifest

router = APIRouter()

ns_pkg = openapi_server.impl
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.get(
    "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json",
    responses={
        200: {"model": OldSnapshotsManifest, "description": "Old Minecraft snapshots manifest"},
    },
    tags=["default"],
    summary="Get old Minecraft snapshots manifest",
    response_model_by_alias=True,
)
async def get_old_minecraft_snapshots(
) -> OldSnapshotsManifest:
    """Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL."""
    if not BaseDefaultApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    return await BaseDefaultApi.subclasses[0]().get_old_minecraft_snapshots()


@router.get(
    "/download/Minecraft-JSONs/{versionJsonId}.json",
    responses={
        200: {"model": ArchivedMinecraftVersionInfo, "description": "Archived Minecraft version metadata"},
        404: {"description": "Archived version JSON not found"},
    },
    tags=["default"],
    summary="Get archived Minecraft version info",
    response_model_by_alias=True,
)
async def get_archived_minecraft_version_info(
    versionJsonId: Annotated[str, Field(description="Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.")] = Path(..., description="Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.", examples=["b1.9-pre3"]),
) -> ArchivedMinecraftVersionInfo:
    """Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical."""
    if not BaseDefaultApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    return await BaseDefaultApi.subclasses[0]().get_archived_minecraft_version_info(versionJsonId)
