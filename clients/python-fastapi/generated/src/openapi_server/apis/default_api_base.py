# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401

from pydantic import Field
from typing import Any
from typing_extensions import Annotated
from openapi_server.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo
from openapi_server.models.old_snapshots_manifest import OldSnapshotsManifest


class BaseDefaultApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseDefaultApi.subclasses = BaseDefaultApi.subclasses + (cls,)
    async def get_old_minecraft_snapshots(
        self,
    ) -> OldSnapshotsManifest:
        """Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL."""
        ...


    async def get_archived_minecraft_version_info(
        self,
        versionJsonId: Annotated[str, Field(description="Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.")],
    ) -> ArchivedMinecraftVersionInfo:
        """Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical."""
        ...
