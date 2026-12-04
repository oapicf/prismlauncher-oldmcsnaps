//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//

// ignore_for_file: unused_element
import 'package:built_collection/built_collection.dart';
import 'package:openapi/src/model/model_library.dart';
import 'package:openapi/src/model/asset_index.dart';
import 'package:built_value/json_object.dart';
import 'package:built_value/built_value.dart';
import 'package:built_value/serializer.dart';

part 'archived_minecraft_version_info.g.dart';

/// Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
///
/// Properties:
/// * [id] 
/// * [type] 
/// * [time] - Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
/// * [releaseTime] - Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
/// * [assets] 
/// * [assetIndex] 
/// * [mainClass] 
/// * [minecraftArguments] - Legacy launcher argument template used by older version JSON files.
/// * [minimumLauncherVersion] 
/// * [libraries] 
@BuiltValue()
abstract class ArchivedMinecraftVersionInfo implements Built<ArchivedMinecraftVersionInfo, ArchivedMinecraftVersionInfoBuilder> {
  @BuiltValueField(wireName: r'id')
  String? get id;

  @BuiltValueField(wireName: r'type')
  String? get type;

  /// Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  @BuiltValueField(wireName: r'time')
  String? get time;

  /// Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
  @BuiltValueField(wireName: r'releaseTime')
  String? get releaseTime;

  @BuiltValueField(wireName: r'assets')
  String? get assets;

  @BuiltValueField(wireName: r'assetIndex')
  AssetIndex? get assetIndex;

  @BuiltValueField(wireName: r'mainClass')
  String? get mainClass;

  /// Legacy launcher argument template used by older version JSON files.
  @BuiltValueField(wireName: r'minecraftArguments')
  String? get minecraftArguments;

  @BuiltValueField(wireName: r'minimumLauncherVersion')
  int? get minimumLauncherVersion;

  @BuiltValueField(wireName: r'libraries')
  BuiltList<ModelLibrary>? get libraries;

  ArchivedMinecraftVersionInfo._();

  factory ArchivedMinecraftVersionInfo([void updates(ArchivedMinecraftVersionInfoBuilder b)]) = _$ArchivedMinecraftVersionInfo;

  @BuiltValueHook(initializeBuilder: true)
  static void _defaults(ArchivedMinecraftVersionInfoBuilder b) => b;

  @BuiltValueSerializer(custom: true)
  static Serializer<ArchivedMinecraftVersionInfo> get serializer => _$ArchivedMinecraftVersionInfoSerializer();
}

class _$ArchivedMinecraftVersionInfoSerializer implements PrimitiveSerializer<ArchivedMinecraftVersionInfo> {
  @override
  final Iterable<Type> types = const [ArchivedMinecraftVersionInfo, _$ArchivedMinecraftVersionInfo];

  @override
  final String wireName = r'ArchivedMinecraftVersionInfo';

  Iterable<Object?> _serializeProperties(
    Serializers serializers,
    ArchivedMinecraftVersionInfo object, {
    FullType specifiedType = FullType.unspecified,
  }) sync* {
    if (object.id != null) {
      yield r'id';
      yield serializers.serialize(
        object.id,
        specifiedType: const FullType(String),
      );
    }
    if (object.type != null) {
      yield r'type';
      yield serializers.serialize(
        object.type,
        specifiedType: const FullType(String),
      );
    }
    if (object.time != null) {
      yield r'time';
      yield serializers.serialize(
        object.time,
        specifiedType: const FullType(String),
      );
    }
    if (object.releaseTime != null) {
      yield r'releaseTime';
      yield serializers.serialize(
        object.releaseTime,
        specifiedType: const FullType(String),
      );
    }
    if (object.assets != null) {
      yield r'assets';
      yield serializers.serialize(
        object.assets,
        specifiedType: const FullType(String),
      );
    }
    if (object.assetIndex != null) {
      yield r'assetIndex';
      yield serializers.serialize(
        object.assetIndex,
        specifiedType: const FullType(AssetIndex),
      );
    }
    if (object.mainClass != null) {
      yield r'mainClass';
      yield serializers.serialize(
        object.mainClass,
        specifiedType: const FullType(String),
      );
    }
    if (object.minecraftArguments != null) {
      yield r'minecraftArguments';
      yield serializers.serialize(
        object.minecraftArguments,
        specifiedType: const FullType(String),
      );
    }
    if (object.minimumLauncherVersion != null) {
      yield r'minimumLauncherVersion';
      yield serializers.serialize(
        object.minimumLauncherVersion,
        specifiedType: const FullType(int),
      );
    }
    if (object.libraries != null) {
      yield r'libraries';
      yield serializers.serialize(
        object.libraries,
        specifiedType: const FullType(BuiltList, [FullType(ModelLibrary)]),
      );
    }
  }

  @override
  Object serialize(
    Serializers serializers,
    ArchivedMinecraftVersionInfo object, {
    FullType specifiedType = FullType.unspecified,
  }) {
    return _serializeProperties(serializers, object, specifiedType: specifiedType).toList();
  }

  void _deserializeProperties(
    Serializers serializers,
    Object serialized, {
    FullType specifiedType = FullType.unspecified,
    required List<Object?> serializedList,
    required ArchivedMinecraftVersionInfoBuilder result,
    required List<Object?> unhandled,
  }) {
    for (var i = 0; i < serializedList.length; i += 2) {
      final key = serializedList[i] as String;
      final value = serializedList[i + 1];
      switch (key) {
        case r'id':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(String),
          ) as String?;
          if (valueDes == null) continue;
          result.id = valueDes;
          break;
        case r'type':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(String),
          ) as String?;
          if (valueDes == null) continue;
          result.type = valueDes;
          break;
        case r'time':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(String),
          ) as String?;
          if (valueDes == null) continue;
          result.time = valueDes;
          break;
        case r'releaseTime':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(String),
          ) as String?;
          if (valueDes == null) continue;
          result.releaseTime = valueDes;
          break;
        case r'assets':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(String),
          ) as String?;
          if (valueDes == null) continue;
          result.assets = valueDes;
          break;
        case r'assetIndex':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(AssetIndex),
          ) as AssetIndex?;
          if (valueDes == null) continue;
          result.assetIndex = valueDes;
          break;
        case r'mainClass':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(String),
          ) as String?;
          if (valueDes == null) continue;
          result.mainClass = valueDes;
          break;
        case r'minecraftArguments':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(String),
          ) as String?;
          if (valueDes == null) continue;
          result.minecraftArguments = valueDes;
          break;
        case r'minimumLauncherVersion':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(int),
          ) as int?;
          if (valueDes == null) continue;
          result.minimumLauncherVersion = valueDes;
          break;
        case r'libraries':
          final valueDes = serializers.deserialize(
            value,
            specifiedType: const FullType.nullable(BuiltList, [FullType(ModelLibrary)]),
          ) as BuiltList<ModelLibrary>?;
          if (valueDes == null) continue;
          result.libraries.replace(valueDes);
          break;
        default:
          unhandled.add(key);
          unhandled.add(value);
          break;
      }
    }
  }

  @override
  ArchivedMinecraftVersionInfo deserialize(
    Serializers serializers,
    Object serialized, {
    FullType specifiedType = FullType.unspecified,
  }) {
    final result = ArchivedMinecraftVersionInfoBuilder();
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


