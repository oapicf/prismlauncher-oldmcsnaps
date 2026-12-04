package org.openapitools.client.api

import argonaut._
import argonaut.EncodeJson._
import argonaut.DecodeJson._

import org.http4s.{EntityDecoder, EntityEncoder}
import org.http4s.argonaut._
import org.joda.time.DateTime

import java.util.HashMap

import Library._

case class Library (
  /* Maven-style coordinate of the library. */
  name: Option[String],
downloads: Option[Map[String, AnyType]],
natives: Option[Map[String, String]],
extract: Option[Map[String, AnyType]],
rules: Option[List[Map[String, AnyType]]])

object Library {
  import DateTimeCodecs._

  implicit val LibraryCodecJson: CodecJson[Library] = CodecJson.derive[Library]
  implicit val LibraryDecoder: EntityDecoder[Library] = jsonOf[Library]
  implicit val LibraryEncoder: EntityEncoder[Library] = jsonEncoderOf[Library]
}
