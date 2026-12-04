import { Injectable } from '@nestjs/common';
import { Observable } from 'rxjs';
import { ArchivedMinecraftVersionInfo, OldSnapshotsManifest,  } from '../models';


@Injectable()
export abstract class DefaultApi {

  abstract getArchivedMinecraftVersionInfo(versionJsonId: string,  request: Request): ArchivedMinecraftVersionInfo | Promise<ArchivedMinecraftVersionInfo> | Observable<ArchivedMinecraftVersionInfo>;


  abstract getOldMinecraftSnapshots( request: Request): OldSnapshotsManifest | Promise<OldSnapshotsManifest> | Observable<OldSnapshotsManifest>;

} 