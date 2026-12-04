# coding: utf-8

import pytest
import json
from aiohttp import web

from openapi_server.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo
from openapi_server.models.old_snapshots_manifest import OldSnapshotsManifest


pytestmark = pytest.mark.asyncio

async def test_get_archived_minecraft_version_info(client):
    """Test case for get_archived_minecraft_version_info

    Get archived Minecraft version info
    """
    headers = { 
        'Accept': 'application/json',
    }
    response = await client.request(
        method='GET',
        path='/download/Minecraft-JSONs/{version_json_id_jso}'.format(version_json_id='b1.9-pre3'),
        headers=headers,
        )
    assert response.status == 200, 'Response body is : ' + (await response.read()).decode('utf-8')


pytestmark = pytest.mark.asyncio

async def test_get_old_minecraft_snapshots(client):
    """Test case for get_old_minecraft_snapshots

    Get old Minecraft snapshots manifest
    """
    headers = { 
        'Accept': 'application/json',
    }
    response = await client.request(
        method='GET',
        path='/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json',
        headers=headers,
        )
    assert response.status == 200, 'Response body is : ' + (await response.read()).decode('utf-8')

