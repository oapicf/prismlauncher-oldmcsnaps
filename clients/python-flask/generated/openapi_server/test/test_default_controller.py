import unittest

from flask import json

from openapi_server.models.archived_minecraft_version_info import ArchivedMinecraftVersionInfo  # noqa: E501
from openapi_server.models.old_snapshots_manifest import OldSnapshotsManifest  # noqa: E501
from openapi_server.test import BaseTestCase


class TestDefaultController(BaseTestCase):
    """DefaultController integration test stubs"""

    def test_get_archived_minecraft_version_info(self):
        """Test case for get_archived_minecraft_version_info

        Get archived Minecraft version info
        """
        headers = { 
            'Accept': 'application/json',
        }
        response = self.client.open(
            '/download/Minecraft-JSONs/{version_json_id_jso}'.format(version_json_id='b1.9-pre3'),
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get_old_minecraft_snapshots(self):
        """Test case for get_old_minecraft_snapshots

        Get old Minecraft snapshots manifest
        """
        headers = { 
            'Accept': 'application/json',
        }
        response = self.client.open(
            '/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    unittest.main()
