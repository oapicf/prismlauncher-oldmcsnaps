import { ResponseContext, RequestContext, HttpFile, HttpInfo } from '../http/http';
import { Configuration, PromiseConfigurationOptions, wrapOptions } from '../configuration'
import { PromiseMiddleware, Middleware, PromiseMiddlewareWrapper } from '../middleware';

import { ArchivedMinecraftVersionInfo } from '../models/ArchivedMinecraftVersionInfo';
import { AssetIndex } from '../models/AssetIndex';
import { Library } from '../models/Library';
import { OldSnapshot } from '../models/OldSnapshot';
import { OldSnapshotsManifest } from '../models/OldSnapshotsManifest';
import { ObservableDefaultApi } from './ObservableAPI';

import { DefaultApiRequestFactory, DefaultApiResponseProcessor} from "../apis/DefaultApi";
export class PromiseDefaultApi {
    private api: ObservableDefaultApi

    public constructor(
        configuration: Configuration,
        requestFactory?: DefaultApiRequestFactory,
        responseProcessor?: DefaultApiResponseProcessor
    ) {
        this.api = new ObservableDefaultApi(configuration, requestFactory, responseProcessor);
    }

    /**
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
     * Get archived Minecraft version info
     * @param versionJsonId Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
     */
    public getArchivedMinecraftVersionInfoWithHttpInfo(versionJsonId: string, _options?: PromiseConfigurationOptions): Promise<HttpInfo<ArchivedMinecraftVersionInfo>> {
        const observableOptions = wrapOptions(_options);
        const result = this.api.getArchivedMinecraftVersionInfoWithHttpInfo(versionJsonId, observableOptions);
        return result.toPromise();
    }

    /**
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
     * Get archived Minecraft version info
     * @param versionJsonId Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
     */
    public getArchivedMinecraftVersionInfo(versionJsonId: string, _options?: PromiseConfigurationOptions): Promise<ArchivedMinecraftVersionInfo> {
        const observableOptions = wrapOptions(_options);
        const result = this.api.getArchivedMinecraftVersionInfo(versionJsonId, observableOptions);
        return result.toPromise();
    }

    /**
     * Returns PrismLauncher\'s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     * Get old Minecraft snapshots manifest
     */
    public getOldMinecraftSnapshotsWithHttpInfo(_options?: PromiseConfigurationOptions): Promise<HttpInfo<OldSnapshotsManifest>> {
        const observableOptions = wrapOptions(_options);
        const result = this.api.getOldMinecraftSnapshotsWithHttpInfo(observableOptions);
        return result.toPromise();
    }

    /**
     * Returns PrismLauncher\'s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     * Get old Minecraft snapshots manifest
     */
    public getOldMinecraftSnapshots(_options?: PromiseConfigurationOptions): Promise<OldSnapshotsManifest> {
        const observableOptions = wrapOptions(_options);
        const result = this.api.getOldMinecraftSnapshots(observableOptions);
        return result.toPromise();
    }


}



