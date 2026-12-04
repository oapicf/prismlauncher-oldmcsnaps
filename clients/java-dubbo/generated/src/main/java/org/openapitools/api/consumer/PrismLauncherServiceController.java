package org.openapitools.api.consumer;

import org.openapitools.model.OldSnapshotsManifest;
import org.openapitools.model.*;
import org.openapitools.api.interfaces.PrismLauncherService;
import java.util.List;
import java.util.Map;
import java.time.OffsetDateTime;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Generated;


@Generated(value = "org.openapitools.codegen.languages.JavaDubboServerCodegen", comments = "Generator version: 7.26.0")

@RestController
@RequestMapping("/PrismLauncher")
public class PrismLauncherServiceController {

    @DubboReference
    private PrismLauncherService prismLauncherService;

    @RequestMapping(method = RequestMethod.GET, value = "/meta/main/meta/common/mojang-minecraft-old-snapshots.json")
    public OldSnapshotsManifest getOldMinecraftSnapshots(
    ) {
        return prismLauncherService.getOldMinecraftSnapshots();
    }
}
