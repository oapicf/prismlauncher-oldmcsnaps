import { ResponseContext, RequestContext, HttpFile, HttpInfo } from '../http/http';
import { Configuration, ConfigurationOptions, mergeConfiguration } from '../configuration'
import type { Middleware } from '../middleware';
import { Observable, of, from } from '../rxjsStub';
import {mergeMap, map} from  '../rxjsStub';
import { ArchivedMinecraftVersionInfo } from '../models/ArchivedMinecraftVersionInfo';
import { AssetIndex } from '../models/AssetIndex';
import { Library } from '../models/Library';
import { OldSnapshot } from '../models/OldSnapshot';
import { OldSnapshotsManifest } from '../models/OldSnapshotsManifest';

import { DefaultApiRequestFactory, DefaultApiResponseProcessor} from "../apis/DefaultApi";
export class ObservableDefaultApi {
    private requestFactory: DefaultApiRequestFactory;
    private responseProcessor: DefaultApiResponseProcessor;
    private configuration: Configuration;

    public constructor(
        configuration: Configuration,
        requestFactory?: DefaultApiRequestFactory,
        responseProcessor?: DefaultApiResponseProcessor
    ) {
        this.configuration = configuration;
        this.requestFactory = requestFactory || new DefaultApiRequestFactory(configuration);
        this.responseProcessor = responseProcessor || new DefaultApiResponseProcessor();
    }

    /**
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
     * Get archived Minecraft version info
     * @param versionJsonId Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
     */
    public getArchivedMinecraftVersionInfoWithHttpInfo(versionJsonId: string, _options?: ConfigurationOptions): Observable<HttpInfo<ArchivedMinecraftVersionInfo>> {
        const _config = mergeConfiguration(this.configuration, _options);

        const requestContextPromise = this.requestFactory.getArchivedMinecraftVersionInfo(versionJsonId, _config);
        // build promise chain
        let middlewarePreObservable = from<RequestContext>(requestContextPromise);
        for (const middleware of _config.middleware) {
            middlewarePreObservable = middlewarePreObservable.pipe(mergeMap((ctx: RequestContext) => middleware.pre(ctx)));
        }

        return middlewarePreObservable.pipe(mergeMap((ctx: RequestContext) => _config.httpApi.send(ctx))).
            pipe(mergeMap((response: ResponseContext) => {
                let middlewarePostObservable = of(response);
                for (const middleware of _config.middleware.reverse()) {
                    middlewarePostObservable = middlewarePostObservable.pipe(mergeMap((rsp: ResponseContext) => middleware.post(rsp)));
                }
                return middlewarePostObservable.pipe(map((rsp: ResponseContext) => this.responseProcessor.getArchivedMinecraftVersionInfoWithHttpInfo(rsp)));
            }));
    }

    /**
     * Returns the archived Minecraft launcher/version JSON for an old snapshot or pre-release. The value of versionJsonId should come from the basename of the `url` field in the PrismLauncher manifest rather than being derived from the manifest `id`, because the two are not always identical.
     * Get archived Minecraft version info
     * @param versionJsonId Archive.org Minecraft-JSONs filename without the &#x60;.json&#x60; suffix. For example, &#x60;b1.9-pre3&#x60;.
     */
    public getArchivedMinecraftVersionInfo(versionJsonId: string, _options?: ConfigurationOptions): Observable<ArchivedMinecraftVersionInfo> {
        return this.getArchivedMinecraftVersionInfoWithHttpInfo(versionJsonId, _options).pipe(map((apiResponse: HttpInfo<ArchivedMinecraftVersionInfo>) => apiResponse.data));
    }

    /**
     * Returns PrismLauncher\'s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     * Get old Minecraft snapshots manifest
     */
    public getOldMinecraftSnapshotsWithHttpInfo(_options?: ConfigurationOptions): Observable<HttpInfo<OldSnapshotsManifest>> {
        const _config = mergeConfiguration(this.configuration, _options);

        const requestContextPromise = this.requestFactory.getOldMinecraftSnapshots(_config);
        // build promise chain
        let middlewarePreObservable = from<RequestContext>(requestContextPromise);
        for (const middleware of _config.middleware) {
            middlewarePreObservable = middlewarePreObservable.pipe(mergeMap((ctx: RequestContext) => middleware.pre(ctx)));
        }

        return middlewarePreObservable.pipe(mergeMap((ctx: RequestContext) => _config.httpApi.send(ctx))).
            pipe(mergeMap((response: ResponseContext) => {
                let middlewarePostObservable = of(response);
                for (const middleware of _config.middleware.reverse()) {
                    middlewarePostObservable = middlewarePostObservable.pipe(mergeMap((rsp: ResponseContext) => middleware.post(rsp)));
                }
                return middlewarePostObservable.pipe(map((rsp: ResponseContext) => this.responseProcessor.getOldMinecraftSnapshotsWithHttpInfo(rsp)));
            }));
    }

    /**
     * Returns PrismLauncher\'s curated list of old Minecraft snapshots and pre-releases. Each entry includes the canonical Archive.org version JSON URL and the archived client JAR URL.
     * Get old Minecraft snapshots manifest
     */
    public getOldMinecraftSnapshots(_options?: ConfigurationOptions): Observable<OldSnapshotsManifest> {
        return this.getOldMinecraftSnapshotsWithHttpInfo(_options).pipe(map((apiResponse: HttpInfo<OldSnapshotsManifest>) => apiResponse.data));
    }

}
