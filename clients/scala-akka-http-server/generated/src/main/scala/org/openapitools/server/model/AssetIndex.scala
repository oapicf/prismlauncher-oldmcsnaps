package org.openapitools.server.model

import java.net.URI

/**
 * Reference to the Minecraft asset index used by the version.
 *
 * @param id  for example: ''pre-1.6''
 * @param sha1  for example: ''4759bad2824e419da9db32861fcdc3a274336532''
 * @param size  for example: ''73813''
 * @param totalSize  for example: ''49381897''
 * @param url  for example: ''https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json''
*/
final case class AssetIndex (
  id: Option[String] = None,
  sha1: Option[String] = None,
  size: Option[Long] = None,
  totalSize: Option[Long] = None,
  url: Option[URI] = None
)

