//
// AUTO-GENERATED FILE, DO NOT MODIFY!
//
// @dart=2.18

// ignore_for_file: unused_element, unused_import
// ignore_for_file: always_put_required_named_parameters_first
// ignore_for_file: constant_identifier_names
// ignore_for_file: lines_longer_than_80_chars

part of openapi.api;


class DefaultApi {
  DefaultApi([ApiClient? apiClient]) : apiClient = apiClient ?? defaultApiClient;

  final ApiClient apiClient;

  /// Get archived Minecraft version info
  ///
  /// Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
  ///
  /// Note: This method returns the HTTP [Response].
  ///
  /// Parameters:
  ///
  /// * [String] versionJsonId (required):
  ///   Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
  Future<Response> getArchivedMinecraftVersionInfoWithHttpInfo(String versionJsonId, { Future<void>? abortTrigger, }) async {
    // ignore: prefer_const_declarations
    final path = r'/download/Minecraft-JSONs/{versionJsonId}.json'
      .replaceAll('{versionJsonId}', versionJsonId);

    // ignore: prefer_final_locals
    Object? postBody;

    final queryParams = <QueryParam>[];
    final headerParams = <String, String>{};
    final formParams = <String, String>{};

    const contentTypes = <String>[];


    return apiClient.invokeAPI(
      path,
      'GET',
      queryParams,
      postBody,
      headerParams,
      formParams,
      contentTypes.isEmpty ? null : contentTypes.first,
      abortTrigger: abortTrigger,
    );
  }

  /// Get archived Minecraft version info
  ///
  /// Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
  ///
  /// Parameters:
  ///
  /// * [String] versionJsonId (required):
  ///   Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.
  Future<ArchivedMinecraftVersionInfo?> getArchivedMinecraftVersionInfo(String versionJsonId, { Future<void>? abortTrigger, }) async {
    final response = await getArchivedMinecraftVersionInfoWithHttpInfo(versionJsonId, abortTrigger: abortTrigger,);
    if (response.statusCode >= HttpStatus.badRequest) {
      throw ApiException(response.statusCode, await _decodeBodyBytes(response));
    }
    // When a remote server returns no body with a status of 204, we shall not decode it.
    // At the time of writing this, `dart:convert` will throw an "Unexpected end of input"
    // FormatException when trying to decode an empty string.
    if (response.body.isNotEmpty && response.statusCode != HttpStatus.noContent) {
      return await apiClient.deserializeAsync(await _decodeBodyBytes(response), 'ArchivedMinecraftVersionInfo',) as ArchivedMinecraftVersionInfo;
    
    }
    return null;
  }

  /// Get old Minecraft snapshots manifest
  ///
  /// Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
  ///
  /// Note: This method returns the HTTP [Response].
  Future<Response> getOldMinecraftSnapshotsWithHttpInfo({ Future<void>? abortTrigger, }) async {
    // ignore: prefer_const_declarations
    final path = r'/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json';

    // ignore: prefer_final_locals
    Object? postBody;

    final queryParams = <QueryParam>[];
    final headerParams = <String, String>{};
    final formParams = <String, String>{};

    const contentTypes = <String>[];


    return apiClient.invokeAPI(
      path,
      'GET',
      queryParams,
      postBody,
      headerParams,
      formParams,
      contentTypes.isEmpty ? null : contentTypes.first,
      abortTrigger: abortTrigger,
    );
  }

  /// Get old Minecraft snapshots manifest
  ///
  /// Returns PrismLauncher's curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
  Future<OldSnapshotsManifest?> getOldMinecraftSnapshots({ Future<void>? abortTrigger, }) async {
    final response = await getOldMinecraftSnapshotsWithHttpInfo(abortTrigger: abortTrigger,);
    if (response.statusCode >= HttpStatus.badRequest) {
      throw ApiException(response.statusCode, await _decodeBodyBytes(response));
    }
    // When a remote server returns no body with a status of 204, we shall not decode it.
    // At the time of writing this, `dart:convert` will throw an "Unexpected end of input"
    // FormatException when trying to decode an empty string.
    if (response.body.isNotEmpty && response.statusCode != HttpStatus.noContent) {
      return await apiClient.deserializeAsync(await _decodeBodyBytes(response), 'OldSnapshotsManifest',) as OldSnapshotsManifest;
    
    }
    return null;
  }
}
