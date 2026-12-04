package org.openapitools.client.api

import argonaut._
import argonaut.EncodeJson._
import argonaut.DecodeJson._

import org.http4s.{EntityDecoder, EntityEncoder}
import org.http4s.argonaut._
import org.joda.time.DateTime

import java.util.HashMap

import ArchivedMinecraftVersionInfo._

case class ArchivedMinecraftVersionInfo (
  id: Option[String],
`type`: Option[String],
/* Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. */
  time: Option[String],
/* Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. */
  releaseTime: Option[String],
assets: Option[String],
assetIndex: Option[AssetIndex],
mainClass: Option[String],
/* Legacy launcher argument template used by older version JSON files. */
  minecraftArguments: Option[String],
minimumLauncherVersion: Option[Integer],
libraries: Option[List[Library]])

object ArchivedMinecraftVersionInfo {
  import DateTimeCodecs._

  implicit val ArchivedMinecraftVersionInfoCodecJson: CodecJson[ArchivedMinecraftVersionInfo] = CodecJson.derive[ArchivedMinecraftVersionInfo]
  implicit val ArchivedMinecraftVersionInfoDecoder: EntityDecoder[ArchivedMinecraftVersionInfo] = jsonOf[ArchivedMinecraftVersionInfo]
  implicit val ArchivedMinecraftVersionInfoEncoder: EntityEncoder[ArchivedMinecraftVersionInfo] = jsonEncoderOf[ArchivedMinecraftVersionInfo]
}
