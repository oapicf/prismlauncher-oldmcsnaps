//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//
// @dart=2.18

// ignore_for_file: unused_element, unused_import
// ignore_for_file: always_put_required_named_parameters_first
// ignore_for_file: constant_identifier_names
// ignore_for_file: lines_longer_than_80_chars

part of openapi.api;

class OldSnapshotsManifest {
  /// Returns a new [OldSnapshotsManifest] instance.
  OldSnapshotsManifest({
    this.oldSnapshots = const [],
  });

  List<OldSnapshot> oldSnapshots;

  @override
  bool operator ==(Object other) => identical(this, other) || other is OldSnapshotsManifest &&
    _deepEquality.equals(other.oldSnapshots, oldSnapshots);

  @override
  int get hashCode =>
    // ignore: unnecessary_parenthesis
    (oldSnapshots.hashCode);

  @override
  String toString() => 'OldSnapshotsManifest[oldSnapshots=$oldSnapshots]';

  Map<String, dynamic> toJson() {
    final json = <String, dynamic>{};
      json[r'old_snapshots'] = this.oldSnapshots;
    return json;
  }

  /// Returns a new [OldSnapshotsManifest] instance and imports its values from
  /// [value] if it's a [Map], null otherwise.
  // ignore: prefer_constructors_over_static_methods
  static OldSnapshotsManifest? fromJson(dynamic value) {
    if (value is Map) {
      final json = value.cast<String, dynamic>();

      // Ensure that the map contains the required keys.
      // Note 1: the values aren't checked for validity beyond being non-null.
      // Note 2: this code is stripped in release mode!
      assert(() {
        assert(json.containsKey(r'old_snapshots'), 'Required key "OldSnapshotsManifest[old_snapshots]" is missing from JSON.');
        assert(json[r'old_snapshots'] != null, 'Required key "OldSnapshotsManifest[old_snapshots]" has a null value in JSON.');
        return true;
      }());

      return OldSnapshotsManifest(
        oldSnapshots: OldSnapshot.listFromJson(json[r'old_snapshots']),
      );
    }
    return null;
  }

  static List<OldSnapshotsManifest> listFromJson(dynamic json, {bool growable = false,}) {
    final result = <OldSnapshotsManifest>[];
    if (json is List && json.isNotEmpty) {
      for (final row in json) {
        final value = OldSnapshotsManifest.fromJson(row);
        if (value != null) {
          result.add(value);
        }
      }
    }
    return result.toList(growable: growable);
  }

  static Map<String, OldSnapshotsManifest> mapFromJson(dynamic json) {
    final map = <String, OldSnapshotsManifest>{};
    if (json is Map && json.isNotEmpty) {
      json = json.cast<String, dynamic>(); // ignore: parameter_assignments
      for (final entry in json.entries) {
        final value = OldSnapshotsManifest.fromJson(entry.value);
        if (value != null) {
          map[entry.key] = value;
        }
      }
    }
    return map;
  }

  // maps a json object with a list of OldSnapshotsManifest-objects as value to a dart map
  static Map<String, List<OldSnapshotsManifest>> mapListFromJson(dynamic json, {bool growable = false,}) {
    final map = <String, List<OldSnapshotsManifest>>{};
    if (json is Map && json.isNotEmpty) {
      // ignore: parameter_assignments
      json = json.cast<String, dynamic>();
      for (final entry in json.entries) {
        map[entry.key] = OldSnapshotsManifest.listFromJson(entry.value, growable: growable,);
      }
    }
    return map;
  }

  /// The list of required keys that must be present in a JSON.
  static const requiredKeys = <String>{
    'old_snapshots',
  };
}

