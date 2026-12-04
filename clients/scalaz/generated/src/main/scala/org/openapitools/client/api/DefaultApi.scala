package org.openapitools.client.api

import argonaut._
import argonaut.EncodeJson._
import argonaut.DecodeJson._

import java.io.File
import java.net.URLEncoder
import java.util.UUID

import org.http4s._
import org.http4s.{EntityDecoder, EntityEncoder}
import org.http4s.argonaut._
import org.http4s.client._
import org.http4s.client.blaze.PooledHttp1Client
import org.http4s.headers._

import org.joda.time.DateTime

import scalaz.concurrent.Task

import HelperCodecs._

import org.openapitools.client.api.ArchivedMinecraftVersionInfo
import org.openapitools.client.api.OldSnapshotsManifest

object DefaultApi {

  val client = PooledHttp1Client()

  def escape(value: String): String = URLEncoder.encode(value, "utf-8").replaceAll("\\+", "%20")

  def getArchivedMinecraftVersionInfo(host: String, versionJsonId: String): Task[ArchivedMinecraftVersionInfo] = {
    implicit val returnTypeDecoder: EntityDecoder[ArchivedMinecraftVersionInfo] = jsonOf[ArchivedMinecraftVersionInfo]

    val path = "/download/Minecraft-JSONs/{versionJsonId}.json".replaceAll("\\{" + "versionJsonId" + "\\}",escape(versionJsonId.toString))

    val httpMethod = Method.GET
    val contentType = `Content-Type`(MediaType.`application/json`)
    val headers = Headers(
      )
    val queryParams = Query(
      )

    for {
      uri           <- Task.fromDisjunction(Uri.fromString(host + path))
      uriWithParams =  uri.copy(query = queryParams)
      req           =  Request(method = httpMethod, uri = uriWithParams, headers = headers.put(contentType))
      resp          <- client.expect[ArchivedMinecraftVersionInfo](req)

    } yield resp
  }

  def getOldMinecraftSnapshots(host: String): Task[OldSnapshotsManifest] = {
    implicit val returnTypeDecoder: EntityDecoder[OldSnapshotsManifest] = jsonOf[OldSnapshotsManifest]

    val path = "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"

    val httpMethod = Method.GET
    val contentType = `Content-Type`(MediaType.`application/json`)
    val headers = Headers(
      )
    val queryParams = Query(
      )

    for {
      uri           <- Task.fromDisjunction(Uri.fromString(host + path))
      uriWithParams =  uri.copy(query = queryParams)
      req           =  Request(method = httpMethod, uri = uriWithParams, headers = headers.put(contentType))
      resp          <- client.expect[OldSnapshotsManifest](req)

    } yield resp
  }

}

class HttpServiceDefaultApi(service: HttpService) {
  val client = Client.fromHttpService(service)

  def escape(value: String): String = URLEncoder.encode(value, "utf-8").replaceAll("\\+", "%20")

  def getArchivedMinecraftVersionInfo(versionJsonId: String): Task[ArchivedMinecraftVersionInfo] = {
    implicit val returnTypeDecoder: EntityDecoder[ArchivedMinecraftVersionInfo] = jsonOf[ArchivedMinecraftVersionInfo]

    val path = "/download/Minecraft-JSONs/{versionJsonId}.json".replaceAll("\\{" + "versionJsonId" + "\\}",escape(versionJsonId.toString))

    val httpMethod = Method.GET
    val contentType = `Content-Type`(MediaType.`application/json`)
    val headers = Headers(
      )
    val queryParams = Query(
      )

    for {
      uri           <- Task.fromDisjunction(Uri.fromString(path))
      uriWithParams =  uri.copy(query = queryParams)
      req           =  Request(method = httpMethod, uri = uriWithParams, headers = headers.put(contentType))
      resp          <- client.expect[ArchivedMinecraftVersionInfo](req)

    } yield resp
  }

  def getOldMinecraftSnapshots(): Task[OldSnapshotsManifest] = {
    implicit val returnTypeDecoder: EntityDecoder[OldSnapshotsManifest] = jsonOf[OldSnapshotsManifest]

    val path = "/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json"

    val httpMethod = Method.GET
    val contentType = `Content-Type`(MediaType.`application/json`)
    val headers = Headers(
      )
    val queryParams = Query(
      )

    for {
      uri           <- Task.fromDisjunction(Uri.fromString(path))
      uriWithParams =  uri.copy(query = queryParams)
      req           =  Request(method = httpMethod, uri = uriWithParams, headers = headers.put(contentType))
      resp          <- client.expect[OldSnapshotsManifest](req)

    } yield resp
  }

}
