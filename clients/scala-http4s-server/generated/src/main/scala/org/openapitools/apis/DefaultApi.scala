package org.openapitools.apis

import org.openapitools.apis.path._
import org.openapitools.apis.query._

import org.openapitools.models.ArchivedMinecraftVersionInfo
import org.openapitools.models.OldSnapshotsManifest


import cats.Monad
import cats.syntax.all._

import org.http4s._
import org.http4s.circe._
import org.http4s.server._
import org.http4s.headers._
import org.http4s.dsl.Http4sDsl
import org.http4s.circe.CirceEntityEncoder._

final case class DefaultApiRoutes[
  F[_]: JsonDecoder: Monad
](delegate: DefaultApiDelegate[F]) extends Http4sDsl[F] {
  object getArchivedMinecraftVersionInfo {
    import DefaultApiDelegate.getArchivedMinecraftVersionInfoResponses


    val route = HttpRoutes.of[F] {
      case req @ GET -> Root / "download" / "Minecraft-JSONs" / "{versionJsonId}.json" =>
        delegate.getArchivedMinecraftVersionInfo.handle(req, versionJsonId, responses)

    }


    val responses: getArchivedMinecraftVersionInfoResponses[F] = new getArchivedMinecraftVersionInfoResponses[F] {
      def resp200(value: ArchivedMinecraftVersionInfo): F[Response[F]] = Ok(value)
      def resp404(): F[Response[F]] = NotFound()
    }
  }
  object getOldMinecraftSnapshots {
    import DefaultApiDelegate.getOldMinecraftSnapshotsResponses


    val route = HttpRoutes.of[F] {
      case req @ GET -> Root / "PrismLauncher" / "meta" / "main" / "meta" / "common" / "mojang-minecraft-old-snapshots.json" =>
        delegate.getOldMinecraftSnapshots.handle(req, responses)

    }


    val responses: getOldMinecraftSnapshotsResponses[F] = new getOldMinecraftSnapshotsResponses[F] {
      def resp200(value: OldSnapshotsManifest): F[Response[F]] = Ok(value)
    }
  }

  val routes =
    getArchivedMinecraftVersionInfo.route <+>
    getOldMinecraftSnapshots.route
}

object DefaultApiDelegate {
  trait getArchivedMinecraftVersionInfoResponses[F[_]] {
    def resp200(value: ArchivedMinecraftVersionInfo): F[Response[F]]
    def resp404(): F[Response[F]]
  }

  trait getOldMinecraftSnapshotsResponses[F[_]] {
    def resp200(value: OldSnapshotsManifest): F[Response[F]]
  }

}

trait DefaultApiDelegate[F[_]] {

  trait getArchivedMinecraftVersionInfo {
    import DefaultApiDelegate.getArchivedMinecraftVersionInfoResponses

    def handle(
      req: Request[F],
      versionJsonId: ,
      responses: getArchivedMinecraftVersionInfoResponses[F]
    ): F[Response[F]]

  }
  def getArchivedMinecraftVersionInfo: getArchivedMinecraftVersionInfo


  trait getOldMinecraftSnapshots {
    import DefaultApiDelegate.getOldMinecraftSnapshotsResponses

    def handle(
      req: Request[F],
      responses: getOldMinecraftSnapshotsResponses[F]
    ): F[Response[F]]

  }
  def getOldMinecraftSnapshots: getOldMinecraftSnapshots

}