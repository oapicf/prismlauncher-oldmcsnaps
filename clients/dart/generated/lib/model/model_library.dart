//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//
// @dart=2.18

// ignore_for_file: unused_element, unused_import
// ignore_for_file: always_put_required_named_parameters_first
// ignore_for_file: constant_identifier_names
// ignore_for_file: lines_longer_than_80_chars

part of openapi.api;

class ModelLibrary {
  /// Returns a new [ModelLibrary] instance.
  ModelLibrary({
    this.name,
    this.downloads = const {},
    this.natives = const {},
    this.extract = const {},
    this.rules = const [],
  });

  /// Maven-style coordinate of the library.
  ///
  /// Please note: This property should have been non-nullable! Since the specification file
  /// does not include a default value (using the "default:" property), however, the generated
  /// source code must fall back to having a nullable type.
  /// Consider adding a "default:" property in the specification file to hide this note.
  ///
  String? name;

  Map<String, Object> downloads;

  Map<String, String> natives;

  Map<String, Object> extract;

  List<Map<String, Object>> rules;

  @override
  bool operator ==(Object other) => identical(this, other) || other is ModelLibrary &&
    other.name == name &&
    _deepEquality.equals(other.downloads, downloads) &&
    _deepEquality.equals(other.natives, natives) &&
    _deepEquality.equals(other.extract, extract) &&
    _deepEquality.equals(other.rules, rules);

  @override
  int get hashCode =>
    // ignore: unnecessary_parenthesis
    (name == null ? 0 : name!.hashCode) +
    (downloads.hashCode) +
    (natives.hashCode) +
    (extract.hashCode) +
    (rules.hashCode);

  @override
  String toString() => 'ModelLibrary[name=$name, downloads=$downloads, natives=$natives, extract=$extract, rules=$rules]';

  Map<String, dynamic> toJson() {
    final json = <String, dynamic>{};
    if (this.name != null) {
      json[r'name'] = this.name;
    } else {
      json[r'name'] = null;
    }
      json[r'downloads'] = this.downloads;
      json[r'natives'] = this.natives;
      json[r'extract'] = this.extract;
      json[r'rules'] = this.rules;
    return json;
  }

  /// Returns a new [ModelLibrary] instance and imports its values from
  /// [value] if it's a [Map], null otherwise.
  // ignore: prefer_constructors_over_static_methods
  static ModelLibrary? fromJson(dynamic value) {
    if (value is Map) {
      final json = value.cast<String, dynamic>();

      // Ensure that the map contains the required keys.
      // Note 1: the values aren't checked for validity beyond being non-null.
      // Note 2: this code is stripped in release mode!
      assert(() {
        return true;
      }());

      return ModelLibrary(
        name: mapValueOfType<String>(json, r'name'),
        downloads: mapCastOfType<String, Object>(json, r'downloads') ?? const {},
        natives: mapCastOfType<String, String>(json, r'natives') ?? const {},
        extract: mapCastOfType<String, Object>(json, r'extract') ?? const {},
        rules: Map.listFromJson(json[r'rules']),
      );
    }
    return null;
  }

  static List<ModelLibrary> listFromJson(dynamic json, {bool growable = false,}) {
    final result = <ModelLibrary>[];
    if (json is List && json.isNotEmpty) {
      for (final row in json) {
        final value = ModelLibrary.fromJson(row);
        if (value != null) {
          result.add(value);
        }
      }
    }
    return result.toList(growable: growable);
  }

  static Map<String, ModelLibrary> mapFromJson(dynamic json) {
    final map = <String, ModelLibrary>{};
    if (json is Map && json.isNotEmpty) {
      json = json.cast<String, dynamic>(); // ignore: parameter_assignments
      for (final entry in json.entries) {
        final value = ModelLibrary.fromJson(entry.value);
        if (value != null) {
          map[entry.key] = value;
        }
      }
    }
    return map;
  }

  // maps a json object with a list of ModelLibrary-objects as value to a dart map
  static Map<String, List<ModelLibrary>> mapListFromJson(dynamic json, {bool growable = false,}) {
    final map = <String, List<ModelLibrary>>{};
    if (json is Map && json.isNotEmpty) {
      // ignore: parameter_assignments
      json = json.cast<String, dynamic>();
      for (final entry in json.entries) {
        map[entry.key] = ModelLibrary.listFromJson(entry.value, growable: growable,);
      }
    }
    return map;
  }

  /// The list of required keys that must be present in a JSON.
  static const requiredKeys = <String>{
  };
}

