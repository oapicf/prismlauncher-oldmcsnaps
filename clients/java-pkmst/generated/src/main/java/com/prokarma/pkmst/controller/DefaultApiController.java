package com.prokarma.pkmst.controller;

import com.prokarma.pkmst.model.ArchivedMinecraftVersionInfo;
import com.prokarma.pkmst.model.OldSnapshotsManifest;

import io.swagger.annotations.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
/**
 * Api implementation
 * @author pkmst
 *
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaPKMSTServerCodegen", date = "2026-12-04T13:47:36.171483977Z[Etc/UTC]", comments = "Generator version: 7.26.0")
@Controller
public class DefaultApiController implements DefaultApi {
    private final ObjectMapper objectMapper;
@Autowired
    public DefaultApiController(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public ResponseEntity<ArchivedMinecraftVersionInfo> getArchivedMinecraftVersionInfo(@ApiParam(value = "Archive.org Minecraft-JSONs filename without the `.json` suffix. For example, `b1.9-pre3`.",required=true ) @PathVariable("versionJsonId") String versionJsonId,
        @RequestHeader(value = "Accept", required = false) String accept) throws Exception {
        // do some magic!

        if (accept != null && accept.contains("application/json")) {
            return new ResponseEntity<ArchivedMinecraftVersionInfo>(objectMapper.readValue("", ArchivedMinecraftVersionInfo.class), HttpStatus.OK);
        }

        return new ResponseEntity<ArchivedMinecraftVersionInfo>(HttpStatus.OK);
    }

    public ResponseEntity<OldSnapshotsManifest> getOldMinecraftSnapshots(@RequestHeader(value = "Accept", required = false) String accept) throws Exception {
        // do some magic!

        if (accept != null && accept.contains("application/json")) {
            return new ResponseEntity<OldSnapshotsManifest>(objectMapper.readValue("", OldSnapshotsManifest.class), HttpStatus.OK);
        }

        return new ResponseEntity<OldSnapshotsManifest>(HttpStatus.OK);
    }

}
