package org.openapitools.server.model


/**
 * Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 *
 * @param name Maven-style coordinate of the library. for example: ''net.minecraft:launchwrapper:1.5''
 * @param downloads  for example: ''null''
 * @param natives  for example: ''null''
 * @param extract  for example: ''null''
 * @param rules  for example: ''null''
*/
final case class Library (
  name: Option[String] = None,
  downloads: Option[Map[String, AnyType]] = None,
  natives: Option[Map[String, String]] = None,
  extract: Option[Map[String, AnyType]] = None,
  rules: Option[Seq[Map[String, AnyType]]] = None
)

