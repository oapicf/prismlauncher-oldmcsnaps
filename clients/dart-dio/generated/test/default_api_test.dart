import 'package:test/test.dart';
import 'package:openapi/openapi.dart';


/// tests for DefaultApi
void main() {
  final instance = Openapi().getDefaultApi();

  group(DefaultApi, () {
    // Get archived Minecraft version info
    //
    // Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
    //
    //Future<ArchivedMinecraftVersionInfo> getArchivedMinecraftVersionInfo(String versionJsonId) async
    test('test getArchivedMinecraftVersionInfo', () async {
      // TODO
    });

    // Get old Minecraft snapshots manifest
    //
    // Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
    //
    //Future<OldSnapshotsManifest> getOldMinecraftSnapshots() async
    test('test getOldMinecraftSnapshots', () async {
      // TODO
    });

  });
}
