

/**
 * Reference to the Minecraft asset index used by the version.
 */
export interface AssetIndex { 
  [key: string]: any | any;


  id?: string;
  sha1?: string;
  size?: number;
  totalSize?: number;
  url?: string;
}

