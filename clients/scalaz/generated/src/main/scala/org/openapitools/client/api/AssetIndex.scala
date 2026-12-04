package org.openapitools.client.api

import argonaut._
import argonaut.EncodeJson._
import argonaut.DecodeJson._

import org.http4s.{EntityDecoder, EntityEncoder}
import org.http4s.argonaut._
import org.joda.time.DateTime

import java.net.URI
import java.util.HashMap

import AssetIndex._

case class AssetIndex (
  id: Option[String],
sha1: Option[String],
size: Option[Long],
totalSize: Option[Long],
url: Option[URI])

object AssetIndex {
  import DateTimeCodecs._

  implicit val AssetIndexCodecJson: CodecJson[AssetIndex] = CodecJson.derive[AssetIndex]
  implicit val AssetIndexDecoder: EntityDecoder[AssetIndex] = jsonOf[AssetIndex]
  implicit val AssetIndexEncoder: EntityEncoder[AssetIndex] = jsonEncoderOf[AssetIndex]
}
