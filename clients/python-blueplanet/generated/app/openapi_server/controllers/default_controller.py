import connexion

from app.openapi_server.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo  # noqa: E501
from app.openapi_server.models.old_snapshots_manifest import OldSnapshotsManifest  # noqa: E501
from openapi_server import util


def get_archived_minecraft_version_info(version_json_id):  # noqa: E501
    """Get archived Minecraft version info

    Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the &#x60;url&#x60; field in the PrismLauncher manifest rather than being derived from the manifest &#x60;id&#x60;, because the two are not always identical. # noqa: E501

    :param version_json_id: Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
    :type version_json_id: str

    :rtype: ArchivedMinecraftVersionInfo
    """
    return 'do some magic!'


def get_old_minecraft_snapshots():  # noqa: E501
    """Get old Minecraft snapshots manifest

    Returns PrismLauncher&#39;s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL. # noqa: E501


    :rtype: OldSnapshotsManifest
    """
    return 'do some magic!'
