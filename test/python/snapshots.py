import re
import unittest
import prismlauncheroldmcsnaps
from prismlauncheroldmcsnaps.rest import ApiException

SHA1_PATTERN = re.compile(r'^[0-9a-fA-F]{40}$')


def version_json_id_from_url(url):
    # The Archive.org version JSON ID must be derived from the basename of the
    # manifest entry's url, not from its id (e.g. id 1_2 maps to 1.2.json).
    return url.rsplit('/', 1)[-1].removesuffix('.json')


def get_old_minecraft_snapshots(api_instance):
    # raw.githubusercontent.com serves the manifest JSON as text/plain, which the
    # generated client refuses to deserialise, so the raw body is parsed through
    # the generated OldSnapshotsManifest model instead.
    response = api_instance.get_old_minecraft_snapshots_without_preload_content()
    if response.status != 200:
        raise ApiException(status=response.status, reason=response.reason)
    return prismlauncheroldmcsnaps.OldSnapshotsManifest.from_json(response.data.decode('utf-8'))


class TestPrismLauncherOldMcSnaps(unittest.TestCase):

    def setUp(self):
        api_client = prismlauncheroldmcsnaps.ApiClient(prismlauncheroldmcsnaps.Configuration())
        self.api_instance = prismlauncheroldmcsnaps.DefaultApi(api_client)

    def test_get_old_minecraft_snapshots(self):
        try:
            manifest = get_old_minecraft_snapshots(self.api_instance)
        except ApiException as e:
            self.fail('Exception when calling DefaultApi->get_old_minecraft_snapshots: %s\n' % e)

        self.assertIsInstance(manifest, prismlauncheroldmcsnaps.OldSnapshotsManifest)
        self.assertGreater(len(manifest.old_snapshots), 0)
        for old_snapshot in manifest.old_snapshots:
            print('id: %s, url: %s' % (old_snapshot.id, old_snapshot.url))
            self.assertIsInstance(old_snapshot.id, str)
            self.assertIsInstance(old_snapshot.wiki, str)
            self.assertIsInstance(old_snapshot.url, str)
            self.assertRegex(old_snapshot.sha1, SHA1_PATTERN)
            self.assertIsInstance(old_snapshot.size, int)
            self.assertIsInstance(old_snapshot.jar, str)

    def test_get_archived_minecraft_version_info(self):
        try:
            info = self.api_instance.get_archived_minecraft_version_info('b1.9-pre3')
        except ApiException as e:
            self.fail('Exception when calling DefaultApi->get_archived_minecraft_version_info: %s\n' % e)

        print('id: %s, type: %s' % (info.id, info.type))
        self.assertEqual(info.id, 'b1.9-pre3')
        self.assertEqual(info.type, 'snapshot')
        self.assertEqual(info.release_time, '2011-10-06')
        self.assertEqual(info.assets, 'pre-1.6')
        self.assertEqual(info.main_class, 'net.minecraft.launchwrapper.Launch')
        self.assertEqual(info.minimum_launcher_version, 4)
        self.assertEqual(info.asset_index.id, 'pre-1.6')
        self.assertEqual(info.asset_index.sha1, '4759bad2824e419da9db32861fcdc3a274336532')
        self.assertEqual(info.asset_index.size, 73813)
        self.assertEqual(info.asset_index.total_size, 49381897)
        self.assertGreater(len(info.libraries), 0)
        for library in info.libraries:
            self.assertIsInstance(library.name, str)

    def test_get_archived_minecraft_version_info_for_manifest_entry(self):
        try:
            manifest = get_old_minecraft_snapshots(self.api_instance)
            old_snapshot = manifest.old_snapshots[0]
            version_json_id = version_json_id_from_url(old_snapshot.url)
            print('manifest id: %s, version JSON id: %s' % (old_snapshot.id, version_json_id))
            info = self.api_instance.get_archived_minecraft_version_info(version_json_id)
        except ApiException as e:
            self.fail('Exception when calling DefaultApi: %s\n' % e)

        self.assertEqual(info.id, version_json_id)
        self.assertIsInstance(info.main_class, str)
