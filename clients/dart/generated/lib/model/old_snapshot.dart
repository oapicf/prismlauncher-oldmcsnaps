//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//
// @dart=2.18

// ignore_for_file: unused_element, unused_import
// ignore_for_file: always_put_required_named_parameters_first
// ignore_for_file: constant_identifier_names
// ignore_for_file: lines_longer_than_80_chars

part of openapi.api;

class OldSnapshot {
  /// Returns a new [OldSnapshot] instance.
  OldSnapshot({
    required this.id,
    required this.wiki,
    required this.url,
    required this.sha1,
    required this.size,
    required this.jar,
  });

  /// PrismLauncher's identifier for the Minecraft version.
  String id;

  /// Minecraft Wiki page for the version.
  String wiki;

  /// URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
  String url;

  /// SHA-1 digest of the archived client JAR.
  String sha1;

  /// Size of the archived client JAR in bytes.
  ///
  /// Minimum value: 0
  int size;

  /// Direct URL of the archived Minecraft client JAR.
  String jar;

  @override
  bool operator ==(Object other) => identical(this, other) || other is OldSnapshot &&
    other.id == id &&
    other.wiki == wiki &&
    other.url == url &&
    other.sha1 == sha1 &&
    other.size == size &&
    other.jar == jar;

  @override
  int get hashCode =>
    // ignore: unnecessary_parenthesis
    (id.hashCode) +
    (wiki.hashCode) +
    (url.hashCode) +
    (sha1.hashCode) +
    (size.hashCode) +
    (jar.hashCode);

  @override
  String toString() => 'OldSnapshot[id=$id, wiki=$wiki, url=$url, sha1=$sha1, size=$size, jar=$jar]';

  Map<String, dynamic> toJson() {
    final json = <String, dynamic>{};
      json[r'id'] = this.id;
      json[r'wiki'] = this.wiki;
      json[r'url'] = this.url;
      json[r'sha1'] = this.sha1;
      json[r'size'] = this.size;
      json[r'jar'] = this.jar;
    return json;
  }

  /// Returns a new [OldSnapshot] instance and imports its values from
  /// [value] if it's a [Map], null otherwise.
  // ignore: prefer_constructors_over_static_methods
  static OldSnapshot? fromJson(dynamic value) {
    if (value is Map) {
      final json = value.cast<String, dynamic>();

      // Ensure that the map contains the required keys.
      // Note 1: the values aren't checked for validity beyond being non-null.
      // Note 2: this code is stripped in release mode!
      assert(() {
        assert(json.containsKey(r'id'), 'Required key "OldSnapshot[id]" is missing from JSON.');
        assert(json[r'id'] != null, 'Required key "OldSnapshot[id]" has a null value in JSON.');
        assert(json.containsKey(r'wiki'), 'Required key "OldSnapshot[wiki]" is missing from JSON.');
        assert(json[r'wiki'] != null, 'Required key "OldSnapshot[wiki]" has a null value in JSON.');
        assert(json.containsKey(r'url'), 'Required key "OldSnapshot[url]" is missing from JSON.');
        assert(json[r'url'] != null, 'Required key "OldSnapshot[url]" has a null value in JSON.');
        assert(json.containsKey(r'sha1'), 'Required key "OldSnapshot[sha1]" is missing from JSON.');
        assert(json[r'sha1'] != null, 'Required key "OldSnapshot[sha1]" has a null value in JSON.');
        assert(json.containsKey(r'size'), 'Required key "OldSnapshot[size]" is missing from JSON.');
        assert(json[r'size'] != null, 'Required key "OldSnapshot[size]" has a null value in JSON.');
        assert(json.containsKey(r'jar'), 'Required key "OldSnapshot[jar]" is missing from JSON.');
        assert(json[r'jar'] != null, 'Required key "OldSnapshot[jar]" has a null value in JSON.');
        return true;
      }());

      return OldSnapshot(
        id: mapValueOfType<String>(json, r'id')!,
        wiki: mapValueOfType<String>(json, r'wiki')!,
        url: mapValueOfType<String>(json, r'url')!,
        sha1: mapValueOfType<String>(json, r'sha1')!,
        size: mapValueOfType<int>(json, r'size')!,
        jar: mapValueOfType<String>(json, r'jar')!,
      );
    }
    return null;
  }

  static List<OldSnapshot> listFromJson(dynamic json, {bool growable = false,}) {
    final result = <OldSnapshot>[];
    if (json is List && json.isNotEmpty) {
      for (final row in json) {
        final value = OldSnapshot.fromJson(row);
        if (value != null) {
          result.add(value);
        }
      }
    }
    return result.toList(growable: growable);
  }

  static Map<String, OldSnapshot> mapFromJson(dynamic json) {
    final map = <String, OldSnapshot>{};
    if (json is Map && json.isNotEmpty) {
      json = json.cast<String, dynamic>(); // ignore: parameter_assignments
      for (final entry in json.entries) {
        final value = OldSnapshot.fromJson(entry.value);
        if (value != null) {
          map[entry.key] = value;
        }
      }
    }
    return map;
  }

  // maps a json object with a list of OldSnapshot-objects as value to a dart map
  static Map<String, List<OldSnapshot>> mapListFromJson(dynamic json, {bool growable = false,}) {
    final map = <String, List<OldSnapshot>>{};
    if (json is Map && json.isNotEmpty) {
      // ignore: parameter_assignments
      json = json.cast<String, dynamic>();
      for (final entry in json.entries) {
        map[entry.key] = OldSnapshot.listFromJson(entry.value, growable: growable,);
      }
    }
    return map;
  }

  /// The list of required keys that must be present in a JSON.
  static const requiredKeys = <String>{
    'id',
    'wiki',
    'url',
    'sha1',
    'size',
    'jar',
  };
}

