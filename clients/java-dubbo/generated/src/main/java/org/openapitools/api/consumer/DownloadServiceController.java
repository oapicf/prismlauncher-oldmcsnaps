package org.openapitools.api.consumer;

import org.openapitools.model.ArchivedMinecraftVersionInfo;
import org.openapitools.model.*;
import org.openapitools.api.interfaces.DownloadService;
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
@RequestMapping("/download")
public class DownloadServiceController {

    @DubboReference
    private DownloadService downloadService;

    @RequestMapping(method = RequestMethod.GET, value = "/Minecraft-JSONs/{versionJsonId}.json")
    public ArchivedMinecraftVersionInfo getArchivedMinecraftVersionInfo(
        @RequestParam(name = "versionJsonId") String versionJsonId
    ) {
        return downloadService.getArchivedMinecraftVersionInfo(versionJsonId);
    }
}
