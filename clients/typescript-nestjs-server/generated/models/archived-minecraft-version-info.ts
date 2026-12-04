import { AssetIndex } from './asset-index';
import { Library } from './library';


/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */
export interface ArchivedMinecraftVersionInfo { 
  [key: string]: any | any;


  id?: string;
  type?: string;
  /**
   * Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
   */
  time?: string;
  /**
   * Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string.
   */
  releaseTime?: string;
  assets?: string;
  assetIndex?: AssetIndex;
  mainClass?: string;
  /**
   * Legacy launcher argument template used by older version JSON files.
   */
  minecraftArguments?: string;
  minimumLauncherVersion?: number;
  libraries?: Array<Library>;
}

