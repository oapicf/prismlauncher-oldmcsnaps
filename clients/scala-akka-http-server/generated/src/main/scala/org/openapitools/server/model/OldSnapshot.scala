package org.openapitools.server.model

import java.net.URI

/**
 * @param id PrismLauncher's identifier for the Minecraft version. for example: ''b1_9-pre3''
 * @param wiki Minecraft Wiki page for the version. for example: ''https://minecraft.wiki/w/Java_Edition_b1.9-pre3''
 * @param url URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`. for example: ''https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json''
 * @param sha1 SHA-1 digest of the archived client JAR. for example: ''5b7fe76a602b7511c97740e36dc25040ccb6e76b''
 * @param size Size of the archived client JAR in bytes. for example: ''2087104''
 * @param jar Direct URL of the archived Minecraft client JAR. for example: ''https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar''
*/
final case class OldSnapshot (
  id: String,
  wiki: URI,
  url: URI,
  sha1: String,
  size: Long,
  jar: URI
)

