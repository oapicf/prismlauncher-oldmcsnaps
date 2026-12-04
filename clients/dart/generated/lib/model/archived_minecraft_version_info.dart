//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//
// @dart=2.18

// ignore_for_file: unused_element, unused_import
// ignore_for_file: always_put_required_named_parameters_first
// ignore_for_file: constant_identifier_names
// ignore_for_file: lines_longer_than_80_chars

part of openapi.api;

class ArchivedMinecraftVersionInfo {
  /// Returns a new [ArchivedMinecraftVersionInfo] instance.
  ArchivedMinecraftVersionInfo({
    this.id,
    this.type,
    this.time,
    this.releaseTime,
    this.assets,
    this.assetIndex,
    this.mainClass,
    this.minecraftArguments,
    this.minimumLauncherVersion,
    this.libraries = const [],
  });

  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? id;

  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? type;

  /// Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? time;

  /// Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? releaseTime;

  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? assets;

  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  AssetIndex? assetIndex;

  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? mainClass;

  /// Legacy launcher argument template used by older version JSON files.
  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? minecraftArguments;

  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  int? minimumLauncherVersion;

  List<ModelLibrary> libraries;

  @override
  bool operator ==(Object other) => identical(this, other) || other is ArchivedMinecraftVersionInfo &&
    other.id == id &&
    other.type == type &&
    other.time == time &&
    other.releaseTime == releaseTime &&
    other.assets == assets &&
    other.assetIndex == assetIndex &&
    other.mainClass == mainClass &&
    other.minecraftArguments == minecraftArguments &&
    other.minimumLauncherVersion == minimumLauncherVersion &&
    _deepEquality.equals(other.libraries, libraries);

  @override
  int get hashCode =>
    // ignore: unnecessary_parenthesis
    (id == null ? 0 : id!.hashCode) +
    (type == null ? 0 : type!.hashCode) +
    (time == null ? 0 : time!.hashCode) +
    (releaseTime == null ? 0 : releaseTime!.hashCode) +
    (assets == null ? 0 : assets!.hashCode) +
    (assetIndex == null ? 0 : assetIndex!.hashCode) +
    (mainClass == null ? 0 : mainClass!.hashCode) +
    (minecraftArguments == null ? 0 : minecraftArguments!.hashCode) +
    (minimumLauncherVersion == null ? 0 : minimumLauncherVersion!.hashCode) +
    (libraries.hashCode);

  @override
  String toString() => 'ArchivedMinecraftVersionInfo[id=$id, type=$type, time=$time, releaseTime=$releaseTime, assets=$assets, assetIndex=$assetIndex, mainClass=$mainClass, minecraftArguments=$minecraftArguments, minimumLauncherVersion=$minimumLauncherVersion, libraries=$libraries]';

  Map<String, dynamic> toJson() {
    final json = <String, dynamic>{};
    if (this.id != null) {
      json[r'id'] = this.id;
    } else {
      json[r'id'] = null;
    }
    if (this.type != null) {
      json[r'type'] = this.type;
    } else {
      json[r'type'] = null;
    }
    if (this.time != null) {
      json[r'time'] = this.time;
    } else {
      json[r'time'] = null;
    }
    if (this.releaseTime != null) {
      json[r'releaseTime'] = this.releaseTime;
    } else {
      json[r'releaseTime'] = null;
    }
    if (this.assets != null) {
      json[r'assets'] = this.assets;
    } else {
      json[r'assets'] = null;
    }
    if (this.assetIndex != null) {
      json[r'assetIndex'] = this.assetIndex;
    } else {
      json[r'assetIndex'] = null;
    }
    if (this.mainClass != null) {
      json[r'mainClass'] = this.mainClass;
    } else {
      json[r'mainClass'] = null;
    }
    if (this.minecraftArguments != null) {
      json[r'minecraftArguments'] = this.minecraftArguments;
    } else {
      json[r'minecraftArguments'] = null;
    }
    if (this.minimumLauncherVersion != null) {
      json[r'minimumLauncherVersion'] = this.minimumLauncherVersion;
    } else {
      json[r'minimumLauncherVersion'] = null;
    }
      json[r'libraries'] = this.libraries;
    return json;
  }

  /// Returns a new [ArchivedMinecraftVersionInfo] instance and imports its values from
  /// [value] if it's a [Map], null otherwise.
  // ignore: prefer_constructors_over_static_methods
  static ArchivedMinecraftVersionInfo? fromJson(dynamic value) {
    if (value is Map) {
      final json = value.cast<String, dynamic>();

      // Ensure that the map contains the required keys.
      // Note 1: the values aren't checked for validity beyond being non-null.
      // Note 2: this code is stripped in release mode!
      assert(() {
        return true;
      }());

      return ArchivedMinecraftVersionInfo(
        id: mapValueOfType<String>(json, r'id'),
        type: mapValueOfType<String>(json, r'type'),
        time: mapValueOfType<String>(json, r'time'),
        releaseTime: mapValueOfType<String>(json, r'releaseTime'),
        assets: mapValueOfType<String>(json, r'assets'),
        assetIndex: AssetIndex.fromJson(json[r'assetIndex']),
        mainClass: mapValueOfType<String>(json, r'mainClass'),
        minecraftArguments: mapValueOfType<String>(json, r'minecraftArguments'),
        minimumLauncherVersion: mapValueOfType<int>(json, r'minimumLauncherVersion'),
        libraries: ModelLibrary.listFromJson(json[r'libraries']),
      );
    }
    return null;
  }

  static List<ArchivedMinecraftVersionInfo> listFromJson(dynamic json, {bool growable = false,}) {
    final result = <ArchivedMinecraftVersionInfo>[];
    if (json is List && json.isNotEmpty) {
      for (final row in json) {
        final value = ArchivedMinecraftVersionInfo.fromJson(row);
        if (value != null) {
          result.add(value);
        }
      }
    }
    return result.toList(growable: growable);
  }

  static Map<String, ArchivedMinecraftVersionInfo> mapFromJson(dynamic json) {
    final map = <String, ArchivedMinecraftVersionInfo>{};
    if (json is Map && json.isNotEmpty) {
      json = json.cast<String, dynamic>(); // ignore: parameter_assignments
      for (final entry in json.entries) {
        final value = ArchivedMinecraftVersionInfo.fromJson(entry.value);
        if (value != null) {
          map[entry.key] = value;
        }
      }
    }
    return map;
  }

  // maps a json object with a list of ArchivedMinecraftVersionInfo-objects as value to a dart map
  static Map<String, List<ArchivedMinecraftVersionInfo>> mapListFromJson(dynamic json, {bool growable = false,}) {
    final map = <String, List<ArchivedMinecraftVersionInfo>>{};
    if (json is Map && json.isNotEmpty) {
      // ignore: parameter_assignments
      json = json.cast<String, dynamic>();
      for (final entry in json.entries) {
        map[entry.key] = ArchivedMinecraftVersionInfo.listFromJson(entry.value, growable: growable,);
      }
    }
    return map;
  }

  /// The list of required keys that must be present in a JSON.
  static const requiredKeys = <String>{
  };
}

