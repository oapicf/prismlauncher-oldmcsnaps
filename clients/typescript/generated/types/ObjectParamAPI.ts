import { ResponseContext, RequestContext, HttpFile, HttpInfo } from '../http/http';
import { Configuration, ConfigurationOptions } from '../configuration'
import type { Middleware } from '../middleware';

import { ArchivedMinecraftVersionInfo } from '../models/ArchivedMinecraftVersionInfo';
import { AssetIndex } from '../models/AssetIndex';
import { Library } from '../models/Library';
import { OldSnapshot } from '../models/OldSnapshot';
import { OldSnapshotsManifest } from '../models/OldSnapshotsManifest';

import { ObservableDefaultApi } from "./ObservableAPI";
import { DefaultApiRequestFactory, DefaultApiResponseProcessor} from "../apis/DefaultApi";

export interface DefaultApiGetArchivedMinecraftVersionInfoRequest {
    /**
     * Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
     * Defaults to: undefined
     * @type string
     * @memberof DefaultApigetArchivedMinecraftVersionInfo
     */
    versionJsonId: string
}

export interface DefaultApiGetOldMinecraftSnapshotsRequest {
}

export class ObjectDefaultApi {
    private api: ObservableDefaultApi

    public constructor(configuration: Configuration, requestFactory?: DefaultApiRequestFactory, responseProcessor?: DefaultApiResponseProcessor) {
        this.api = new ObservableDefaultApi(configuration, requestFactory, responseProcessor);
    }

    /**
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
     * Get archived Minecraft version info
     * @param param the request object
     */
    public getArchivedMinecraftVersionInfoWithHttpInfo(param: DefaultApiGetArchivedMinecraftVersionInfoRequest, options?: ConfigurationOptions): Promise<HttpInfo<ArchivedMinecraftVersionInfo>> {
        return this.api.getArchivedMinecraftVersionInfoWithHttpInfo(param.versionJsonId,  options).toPromise();
    }

    /**
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
     * Get archived Minecraft version info
     * @param param the request object
     */
    public getArchivedMinecraftVersionInfo(param: DefaultApiGetArchivedMinecraftVersionInfoRequest, options?: ConfigurationOptions): Promise<ArchivedMinecraftVersionInfo> {
        return this.api.getArchivedMinecraftVersionInfo(param.versionJsonId,  options).toPromise();
    }

    /**
     * Returns PrismLauncher\'s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     * Get old Minecraft snapshots manifest
     * @param param the request object
     */
    public getOldMinecraftSnapshotsWithHttpInfo(param: DefaultApiGetOldMinecraftSnapshotsRequest = {}, options?: ConfigurationOptions): Promise<HttpInfo<OldSnapshotsManifest>> {
        return this.api.getOldMinecraftSnapshotsWithHttpInfo( options).toPromise();
    }

    /**
     * Returns PrismLauncher\'s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     * Get old Minecraft snapshots manifest
     * @param param the request object
     */
    public getOldMinecraftSnapshots(param: DefaultApiGetOldMinecraftSnapshotsRequest = {}, options?: ConfigurationOptions): Promise<OldSnapshotsManifest> {
        return this.api.getOldMinecraftSnapshots( options).toPromise();
    }

}
