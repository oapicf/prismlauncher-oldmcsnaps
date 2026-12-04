import 'package:test/test.dart';
import 'package:openapi/openapi.dart';

// tests for OldSnapshot
void main() {
  final instance = OldSnapshotBuilder();
  // TODO add properties to the builder and call build()

  group(OldSnapshot, () {
    // PrismLauncher's identifier for the Minecraft version.
    // String id
    test('to test the property `id`', () async {
      // TODO
    });

    // Minecraft Wiki page for the version.
    // String wiki
    test('to test the property `wiki`', () async {
      // TODO
    });

    // URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
    // String url
    test('to test the property `url`', () async {
      // TODO
    });

    // SHA-1 digest of the archived client JAR.
    // String sha1
    test('to test the property `sha1`', () async {
      // TODO
    });

    // Size of the archived client JAR in bytes.
    // int size
    test('to test the property `size`', () async {
      // TODO
    });

    // Direct URL of the archived Minecraft client JAR.
    // String jar
    test('to test the property `jar`', () async {
      // TODO
    });

  });
}
