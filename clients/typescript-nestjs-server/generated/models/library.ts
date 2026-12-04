

/**
 * Library dependency of the Minecraft version. Legacy fields such as `natives`, `extract` and `rules` vary between versions and are kept loosely typed.
 */
export interface Library { 
  [key: string]: any | any;


  /**
   * Maven-style coordinate of the library.
   */
  name?: string;
  downloads?: { [key: string]: any; };
  natives?: { [key: string]: string; };
  extract?: { [key: string]: any; };
  rules?: Array<{ [key: string]: any; }>;
}

