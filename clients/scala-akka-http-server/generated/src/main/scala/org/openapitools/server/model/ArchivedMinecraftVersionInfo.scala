package org.openapitools.server.model


/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 *
 * @param id  for example: ''b1.9-pre3''
 * @param `type`  for example: ''snapshot''
 * @param time Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. for example: ''2011-10-06''
 * @param releaseTime Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. for example: ''2011-10-06''
 * @param assets  for example: ''pre-1.6''
 * @param assetIndex  for example: ''null''
 * @param mainClass  for example: ''net.minecraft.launchwrapper.Launch''
 * @param minecraftArguments Legacy launcher argument template used by older version JSON files. for example: ''null''
 * @param minimumLauncherVersion  for example: ''4''
 * @param libraries  for example: ''null''
*/
final case class ArchivedMinecraftVersionInfo (
  id: Option[String] = None,
  `type`: Option[String] = None,
  time: Option[String] = None,
  releaseTime: Option[String] = None,
  assets: Option[String] = None,
  assetIndex: Option[AssetIndex] = None,
  mainClass: Option[String] = None,
  minecraftArguments: Option[String] = None,
  minimumLauncherVersion: Option[Int] = None,
  libraries: Option[Seq[Library]] = None
)

