

export interface OldSnapshot { 
  /**
   * PrismLauncher\'s identifier for the Minecraft version.
   */
  id: string;
  /**
   * Minecraft Wiki page for the version.
   */
  wiki: string;
  /**
   * URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`.
   */
  url: string;
  /**
   * SHA-1 digest of the archived client JAR.
   */
  sha1: string;
  /**
   * Size of the archived client JAR in bytes.
   */
  size: number;
  /**
   * Direct URL of the archived Minecraft client JAR.
   */
  jar: string;
}

