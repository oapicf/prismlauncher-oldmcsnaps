package org.openapitools.models

import java.time._

import io.circe.refined._
import io.circe.syntax._
import io.circe.{ Decoder, Encoder }
import io.circe.generic.semiauto.{ deriveDecoder, deriveEncoder }

import eu.timepit.refined.api.Refined
import eu.timepit.refined.boolean.And
import eu.timepit.refined.numeric.GreaterEqual
import eu.timepit.refined.string.MatchesRegex
import java.net.URI
import scala.collection.immutable.HashMap

/**
* Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
* @param id 
* @param `type` 
* @param time Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
* @param releaseTime Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
* @param assets 
* @param assetIndex 
* @param mainClass 
* @param minecraftArguments Legacy launcher argument template used by older version JSON files.
* @param minimumLauncherVersion 
* @param libraries 
*/

case class ArchivedMinecraftVersionInfo(
  id: Option[String],
  `type`: Option[String],
  time: Option[String],
  releaseTime: Option[String],
  assets: Option[String],
  assetIndex: Option[AssetIndex],
  mainClass: Option[String],
  minecraftArguments: Option[String],
  minimumLauncherVersion: Option[Int],
  libraries: Option[List[Library]]
)
object ArchivedMinecraftVersionInfo {
  implicit val encoderArchivedMinecraftVersionInfo: Encoder[ArchivedMinecraftVersionInfo] = deriveEncoder[ArchivedMinecraftVersionInfo].mapJson(_.dropNullValues)
  implicit val decoderArchivedMinecraftVersionInfo: Decoder[ArchivedMinecraftVersionInfo] = deriveDecoder[ArchivedMinecraftVersionInfo]
}

/**
* Reference to the Minecraft asset index used by the version.
* @param id 
* @param sha1 
* @param size 
* @param totalSize 
* @param url 
*/

case class AssetIndex(
  id: Option[String],
  sha1: Option[Refined[String, MatchesRegex["^[0-9a-fA-F]{40}$"]]],
  size: Option[Refined[Long, GreaterEqual[0]]],
  totalSize: Option[Refined[Long, GreaterEqual[0]]],
  url: Option[URI]
)
object AssetIndex {
  implicit val encoderAssetIndex: Encoder[AssetIndex] = deriveEncoder[AssetIndex].mapJson(_.dropNullValues)
  implicit val decoderAssetIndex: Decoder[AssetIndex] = deriveDecoder[AssetIndex]
}

/**
* Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
* @param name Maven-style coordinate of the library.
* @param downloads 
* @param natives 
* @param extract 
* @param rules 
*/

case class Library(
  name: Option[String],
  downloads: Option[Map[String, AnyType]],
  natives: Option[Map[String, String]],
  extract: Option[Map[String, AnyType]],
  rules: Option[List[Map[String, AnyType]]]
)
object Library {
  implicit val encoderLibrary: Encoder[Library] = deriveEncoder[Library].mapJson(_.dropNullValues)
  implicit val decoderLibrary: Decoder[Library] = deriveDecoder[Library]
}

/**
* 
* @param id PrismLauncher's identifier for the Minecraft version.
* @param wiki Minecraft Wiki page for the version.
* @param url URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
* @param sha1 SHA-1 digest of the archived client JAR.
* @param size Size of the archived client JAR in bytes.
* @param jar Direct URL of the archived Minecraft client JAR.
*/

case class OldSnapshot(
  id: String,
  wiki: URI,
  url: URI,
  sha1: Refined[String, MatchesRegex["^[0-9a-fA-F]{40}$"]],
  size: Refined[Long, GreaterEqual[0]],
  jar: URI
)
object OldSnapshot {
  implicit val encoderOldSnapshot: Encoder[OldSnapshot] = deriveEncoder[OldSnapshot].mapJson(_.dropNullValues)
  implicit val decoderOldSnapshot: Decoder[OldSnapshot] = deriveDecoder[OldSnapshot]
}

/**
* 
* @param oldUnderscoresnapshots 
*/

case class OldSnapshotsManifest(
  oldUnderscoresnapshots: List[OldSnapshot]
)
object OldSnapshotsManifest {
  implicit val encoderOldSnapshotsManifest: Encoder[OldSnapshotsManifest] = deriveEncoder[OldSnapshotsManifest].mapJson(_.dropNullValues)
  implicit val decoderOldSnapshotsManifest: Decoder[OldSnapshotsManifest] = deriveDecoder[OldSnapshotsManifest]
}

