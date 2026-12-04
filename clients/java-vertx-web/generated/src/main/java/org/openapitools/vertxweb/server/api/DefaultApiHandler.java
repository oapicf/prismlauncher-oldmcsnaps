package org.openapitools.vertxweb.server.api;

import org.openapitools.vertxweb.server.model.ArchivedMinecraftVersionInfo;
import org.openapitools.vertxweb.server.model.OldSnapshotsManifest;

import com.fasterxml.jackson.core.type.TypeReference;
import io.vertx.core.json.jackson.DatabindCodec;
import io.vertx.ext.web.openapi.RouterBuilder;
import io.vertx.ext.web.validation.RequestParameters;
import io.vertx.ext.web.validation.RequestParameter;
import io.vertx.ext.web.validation.ValidationHandler;
import io.vertx.ext.web.RoutingContext;
import io.vertx.core.json.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

public class DefaultApiHandler {

    private static final Logger logger = LoggerFactory.getLogger(DefaultApiHandler.class);

    private final DefaultApi api;

    public DefaultApiHandler(DefaultApi api) {
        this.api = api;
    }

    @Deprecated
    public DefaultApiHandler() {
        this(new DefaultApiImpl());
    }

    public void mount(RouterBuilder builder) {
        builder.operation("getArchivedMinecraftVersionInfo").handler(this::getArchivedMinecraftVersionInfo);
        builder.operation("getOldMinecraftSnapshots").handler(this::getOldMinecraftSnapshots);
    }

    private void getArchivedMinecraftVersionInfo(RoutingContext routingContext) {
        logger.info("getArchivedMinecraftVersionInfo()");

        // Param extraction
        RequestParameters requestParameters = routingContext.get(ValidationHandler.REQUEST_CONTEXT_KEY);

        String versionJsonId = requestParameters.pathParameter("versionJsonId") != null ? requestParameters.pathParameter("versionJsonId").getString() : null;

        logger.debug("Parameter versionJsonId is {}", versionJsonId);

        api.getArchivedMinecraftVersionInfo(versionJsonId)
            .onSuccess(apiResponse -> {
                routingContext.response().setStatusCode(apiResponse.getStatusCode());
                if (apiResponse.hasData()) {
                    routingContext.json(apiResponse.getData());
                } else {
                    routingContext.response().end();
                }
            })
            .onFailure(routingContext::fail);
    }

    private void getOldMinecraftSnapshots(RoutingContext routingContext) {
        logger.info("getOldMinecraftSnapshots()");

        // Param extraction
        RequestParameters requestParameters = routingContext.get(ValidationHandler.REQUEST_CONTEXT_KEY);



        api.getOldMinecraftSnapshots()
            .onSuccess(apiResponse -> {
                routingContext.response().setStatusCode(apiResponse.getStatusCode());
                if (apiResponse.hasData()) {
                    routingContext.json(apiResponse.getData());
                } else {
                    routingContext.response().end();
                }
            })
            .onFailure(routingContext::fail);
    }

}
