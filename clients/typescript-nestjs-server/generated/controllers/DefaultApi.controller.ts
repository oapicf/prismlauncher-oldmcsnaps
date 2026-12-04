import { Body, Controller, DefaultValuePipe, Get, Param, ParseIntPipe, ParseFloatPipe, Query, Req } from '@nestjs/common';
import { Observable } from 'rxjs';
import { Cookies, Headers } from '../decorators';
import { DefaultApi } from '../api';
import { ArchivedMinecraftVersionInfo, OldSnapshotsManifest,  } from '../models';

@Controller()
export class DefaultApiController {
  constructor(private readonly defaultApi: DefaultApi) {}

  @Get('/download/Minecraft-JSONs/:versionJsonId.json')
  getArchivedMinecraftVersionInfo(@Param('versionJsonId') versionJsonId: string, @Req() request: Request): ArchivedMinecraftVersionInfo | Promise<ArchivedMinecraftVersionInfo> | Observable<ArchivedMinecraftVersionInfo> {
    return this.defaultApi.getArchivedMinecraftVersionInfo(versionJsonId, request);
  }

  @Get('/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json')
  getOldMinecraftSnapshots(@Req() request: Request): OldSnapshotsManifest | Promise<OldSnapshotsManifest> | Observable<OldSnapshotsManifest> {
    return this.defaultApi.getOldMinecraftSnapshots(request);
  }

} 