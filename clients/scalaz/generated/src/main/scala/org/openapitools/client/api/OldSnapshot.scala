package org.openapitools.client.api

import argonaut._
import argonaut.EncodeJson._
import argonaut.DecodeJson._

import org.http4s.{EntityDecoder, EntityEncoder}
import org.http4s.argonaut._
import org.joda.time.DateTime

import java.net.URI

import OldSnapshot._

case class OldSnapshot (
  /* PrismLauncher's identifier for the Minecraft version. */
  id: String,
/* Minecraft Wiki page for the version. */
  wiki: URI,
/* URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`. */
  url: URI,
/* SHA-1 digest of the archived client JAR. */
  sha1: String,
/* Size of the archived client JAR in bytes. */
  size: Long,
/* Direct URL of the archived Minecraft client JAR. */
  jar: URI)

object OldSnapshot {
  import DateTimeCodecs._

  implicit val OldSnapshotCodecJson: CodecJson[OldSnapshot] = CodecJson.derive[OldSnapshot]
  implicit val OldSnapshotDecoder: EntityDecoder[OldSnapshot] = jsonOf[OldSnapshot]
  implicit val OldSnapshotEncoder: EntityEncoder[OldSnapshot] = jsonEncoderOf[OldSnapshot]
}
