//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//

// ignore_for_file: unused_element
import 'package:built_collection/built_collection.dart';
import 'package:openapi/src/model/old_snapshot.dart';
import 'package:built_value/built_value.dart';
import 'package:built_value/serializer.dart';

part 'old_snapshots_manifest.g.dart';

/// OldSnapshotsManifest
///
/// Properties:
/// * [oldSnapshots] 
@BuiltValue()
abstract class OldSnapshotsManifest implements Built<OldSnapshotsManifest, OldSnapshotsManifestBuilder> {
  @BuiltValueField(wireName: r'old_snapshots')
  BuiltList<OldSnapshot> get oldSnapshots;

  OldSnapshotsManifest._();

  factory OldSnapshotsManifest([void updates(OldSnapshotsManifestBuilder b)]) = _$OldSnapshotsManifest;

  @BuiltValueHook(initializeBuilder: true)
  static void _defaults(OldSnapshotsManifestBuilder b) => b;

  @BuiltValueSerializer(custom: true)
  static Serializer<OldSnapshotsManifest> get serializer => _$OldSnapshotsManifestSerializer();
}

class _$OldSnapshotsManifestSerializer implements PrimitiveSerializer<OldSnapshotsManifest> {
  @override
  final Iterable<Type> types = const [OldSnapshotsManifest, _$OldSnapshotsManifest];

  @override
  final String wireName = r'OldSnapshotsManifest';

  Iterable<Object?> _serializeProperties(
    Serializers serializers,
    OldSnapshotsManifest object, {
    FullType specifiedType = FullType.unspecified,
  }) sync* {
    yield r'old_snapshots';
    yield serializers.serialize(
      object.oldSnapshots,
      specifiedType: const FullType(BuiltList, [FullType(OldSnapshot)]),
    );
  }

  @override
  Object serialize(
    Serializers serializers,
    OldSnapshotsManifest object, {
    FullType specifiedType = FullType.unspecified,
  }) {
    return _serializeProperties(serializers, object, specifiedType: specifiedType).toList();
  }

  void _deserializeProperties(
    Serializers serializers,
    Object serialized, {
    FullType specifiedType = FullType.unspecified,
    required List<Object?> serializedList,
    required OldSnapshotsManifestBuilder result,
    required List<Object?> unhandled,
  }) {
    for (var i = 0; i < serializedList.length; i += 2) {
      final key = serializedList[i] as String;
      final value = serializedList[i + 1];
      switch (key) {
        case r'old_snapshots':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType(BuiltList, [FullType(OldSnapshot)]),
          ) as BuiltList<OldSnapshot>;
          result.oldSnapshots.replace(valueDes);
          break;
        default:
          unhandled.add(key);
          unhandled.add(value);
          break;
      }
    }
  }

  @override
  OldSnapshotsManifest deserialize(
    Serializers serializers,
    Object serialized, {
    FullType specifiedType = FullType.unspecified,
  }) {
    final result = OldSnapshotsManifestBuilder();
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


