from typing import List, Dict
from aiohttp import web

from openapi_server.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo
from openapi_server.models.old_snapshots_manifest import OldSnapshotsManifest
from openapi_server import util


async def get_archived_minecraft_version_info(request: web.Request, version_json_id) -> web.Response:
    """Get archived Minecraft version info

    Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical.

    :param version_json_id: Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
    :type version_json_id: str

    """
    return web.Response(status=200)


async def get_old_minecraft_snapshots(request: web.Request, ) -> web.Response:
    """Get old Minecraft snapshots manifest

    Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.


    """
    return web.Response(status=200)
