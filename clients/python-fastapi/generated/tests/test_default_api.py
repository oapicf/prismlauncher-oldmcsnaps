# coding: utf-8

from fastapi.testclient import TestClient


from pydantic import Field  # noqa: F401
from typing import Any  # noqa: F401
from typing_extensions import Annotated  # noqa: F401
from openapi_server.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo  # noqa: F401
from openapi_server.models.old_snapshots_manifest import OldSnapshotsManifest  # noqa: F401


def test_get_old_minecraft_snapshots(client: TestClient):
    """Test case for get_old_minecraft_snapshots

    Get old Minecraft snapshots manifest
    """

    headers = {
    }
    # uncomment below to make a request
    #response = client.request(
    #    "GET",
    #    "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json",
    #    headers=headers,
    #)

    # uncomment below to assert the status code of the HTTP response
    #assert response.status_code == 200


def test_get_archived_minecraft_version_info(client: TestClient):
    """Test case for get_archived_minecraft_version_info

    Get archived Minecraft version info
    """

    headers = {
    }
    # uncomment below to make a request
    #response = client.request(
    #    "GET",
    #    "/download/Minecraft-JSONs/{versionJsonId}.json".format(versionJsonId='b1.9-pre3'),
    #    headers=headers,
    #)

    # uncomment below to assert the status code of the HTTP response
    #assert response.status_code == 200

