//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//

// ignore_for_file: unused_element
import 'package:built_value/built_value.dart';
import 'package:built_value/serializer.dart';

part 'old_snapshot.g.dart';

/// OldSnapshot
///
/// Properties:
/// * [id] - PrismLauncher's identifier for the Minecraft version.
/// * [wiki] - Minecraft Wiki page for the version.
/// * [url] - URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
/// * [sha1] - SHA-1 digest of the archived client JAR.
/// * [size] - Size of the archived client JAR in bytes.
/// * [jar] - Direct URL of the archived Minecraft client JAR.
@BuiltValue()
abstract class OldSnapshot implements Built<OldSnapshot, OldSnapshotBuilder> {
  /// PrismLauncher's identifier for the Minecraft version.
  @BuiltValueField(wireName: r'id')
  String get id;

  /// Minecraft Wiki page for the version.
  @BuiltValueField(wireName: r'wiki')
  String get wiki;

  /// URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
  @BuiltValueField(wireName: r'url')
  String get url;

  /// SHA-1 digest of the archived client JAR.
  @BuiltValueField(wireName: r'sha1')
  String get sha1;

  /// Size of the archived client JAR in bytes.
  @BuiltValueField(wireName: r'size')
  int get size;

  /// Direct URL of the archived Minecraft client JAR.
  @BuiltValueField(wireName: r'jar')
  String get jar;

  OldSnapshot._();

  factory OldSnapshot([void updates(OldSnapshotBuilder b)]) = _$OldSnapshot;

  @BuiltValueHook(initializeBuilder: true)
  static void _defaults(OldSnapshotBuilder b) => b;

  @BuiltValueSerializer(custom: true)
  static Serializer<OldSnapshot> get serializer => _$OldSnapshotSerializer();
}

class _$OldSnapshotSerializer implements PrimitiveSerializer<OldSnapshot> {
  @override
  final Iterable<Type> types = const [OldSnapshot, _$OldSnapshot];

  @override
  final String wireName = r'OldSnapshot';

  Iterable<Object?> _serializeProperties(
    Serializers serializers,
    OldSnapshot object, {
    FullType specifiedType = FullType.unspecified,
  }) sync* {
    yield r'id';
    yield serializers.serialize(
      object.id,
      specifiedType: const FullType(String),
    );
    yield r'wiki';
    yield serializers.serialize(
      object.wiki,
      specifiedType: const FullType(String),
    );
    yield r'url';
    yield serializers.serialize(
      object.url,
      specifiedType: const FullType(String),
    );
    yield r'sha1';
    yield serializers.serialize(
      object.sha1,
      specifiedType: const FullType(String),
    );
    yield r'size';
    yield serializers.serialize(
      object.size,
      specifiedType: const FullType(int),
    );
    yield r'jar';
    yield serializers.serialize(
      object.jar,
      specifiedType: const FullType(String),
    );
  }

  @override
  Object serialize(
    Serializers serializers,
    OldSnapshot object, {
    FullType specifiedType = FullType.unspecified,
  }) {
    return _serializeProperties(serializers, object, specifiedType: specifiedType).toList();
  }

  void _deserializeProperties(
    Serializers serializers,
    Object serialized, {
    FullType specifiedType = FullType.unspecified,
    required List<Object?> serializedList,
    required OldSnapshotBuilder result,
    required List<Object?> unhandled,
  }) {
    for (var i = 0; i < serializedList.length; i += 2) {
      final key = serializedList[i] as String;
      final value = serializedList[i + 1];
      switch (key) {
        case r'id':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType(String),
          ) as String;
          result.id = valueDes;
          break;
        case r'wiki':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType(String),
          ) as String;
          result.wiki = valueDes;
          break;
        case r'url':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType(String),
          ) as String;
          result.url = valueDes;
          break;
        case r'sha1':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType(String),
          ) as String;
          result.sha1 = valueDes;
          break;
        case r'size':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType(int),
          ) as int;
          result.size = valueDes;
          break;
        case r'jar':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType(String),
          ) as String;
          result.jar = valueDes;
          break;
        default:
          unhandled.add(key);
          unhandled.add(value);
          break;
      }
    }
  }

  @override
  OldSnapshot deserialize(
    Serializers serializers,
    Object serialized, {
    FullType specifiedType = FullType.unspecified,
  }) {
    final result = OldSnapshotBuilder();
    final serializedList = (serialized as Iterable<Object?>).toList();
    final unhandled = <Object?>[];
    _deserializeProperties(
      serializers,
      serialized,
      specifiedType: specifiedType,
      serializedList: serializedList,
      unhandled: unhandled,
      result: result,
    );
    return result.build();
  }
}


