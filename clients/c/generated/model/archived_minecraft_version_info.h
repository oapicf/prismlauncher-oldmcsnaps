/*
 * archived_minecraft_version_info.h
 *
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */

#ifndef _archived_minecraft_version_info_H_
#define _archived_minecraft_version_info_H_

#include <string.h>
#include "../external/cJSON.h"
#include "../include/list.h"
#include "../include/keyValuePair.h"
#include "../include/binary.h"

typedef struct archived_minecraft_version_info_t archived_minecraft_version_info_t;

#include "any_type.h"
#include "asset_index.h"
#include "library.h"



typedef struct archived_minecraft_version_info_t {
    char *id; // string
    char *type; // string
    char *time; // string
    char *release_time; // string
    char *assets; // string
    asset_index_t *asset_index; // custom
    char *main_class; // string
    char *minecraft_arguments; // string
    int *minimum_launcher_version; //numeric
    list_t *libraries; //nonprimitive container

    int _library_owned; // Is the library responsible for freeing this object?
} archived_minecraft_version_info_t;

__attribute__((deprecated)) archived_minecraft_version_info_t *archived_minecraft_version_info_create(
    char *id,
    char *type,
    char *time,
    char *release_time,
    char *assets,
    asset_index_t *asset_index,
    char *main_class,
    char *minecraft_arguments,
    int *minimum_launcher_version,
    list_t *libraries
);

void archived_minecraft_version_info_free(archived_minecraft_version_info_t *archived_minecraft_version_info);

archived_minecraft_version_info_t *archived_minecraft_version_info_parseFromJSON(cJSON *archived_minecraft_version_infoJSON);

cJSON *archived_minecraft_version_info_convertToJSON(archived_minecraft_version_info_t *archived_minecraft_version_info);

#endif /* _archived_minecraft_version_info_H_ */

