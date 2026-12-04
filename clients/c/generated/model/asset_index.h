/*
 * asset_index.h
 *
 * Reference to the Minecraft asset index used by the version.
 */

#ifndef _asset_index_H_
#define _asset_index_H_

#include <string.h>
#include "../external/cJSON.h"
#include "../include/list.h"
#include "../include/keyValuePair.h"
#include "../include/binary.h"

typedef struct asset_index_t asset_index_t;

#include "any_type.h"



typedef struct asset_index_t {
    char *id; // string
    char *sha1; // string
    long *size; //numeric
    long *total_size; //numeric
    char *url; // string

    int _library_owned; // Is the library responsible for freeing this object?
} asset_index_t;

__attribute__((deprecated)) asset_index_t *asset_index_create(
    char *id,
    char *sha1,
    long *size,
    long *total_size,
    char *url
);

void asset_index_free(asset_index_t *asset_index);

asset_index_t *asset_index_parseFromJSON(cJSON *asset_indexJSON);

cJSON *asset_index_convertToJSON(asset_index_t *asset_index);

#endif /* _asset_index_H_ */

