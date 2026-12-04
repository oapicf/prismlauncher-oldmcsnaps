/*
 * old_snapshots_manifest.h
 *
 * 
 */

#ifndef _old_snapshots_manifest_H_
#define _old_snapshots_manifest_H_

#include <string.h>
#include "../external/cJSON.h"
#include "../include/list.h"
#include "../include/keyValuePair.h"
#include "../include/binary.h"

typedef struct old_snapshots_manifest_t old_snapshots_manifest_t;

#include "old_snapshot.h"



typedef struct old_snapshots_manifest_t {
    list_t *old_snapshots; //nonprimitive container

    int _library_owned; // Is the library responsible for freeing this object?
} old_snapshots_manifest_t;

__attribute__((deprecated)) old_snapshots_manifest_t *old_snapshots_manifest_create(
    list_t *old_snapshots
);

void old_snapshots_manifest_free(old_snapshots_manifest_t *old_snapshots_manifest);

old_snapshots_manifest_t *old_snapshots_manifest_parseFromJSON(cJSON *old_snapshots_manifestJSON);

cJSON *old_snapshots_manifest_convertToJSON(old_snapshots_manifest_t *old_snapshots_manifest);

#endif /* _old_snapshots_manifest_H_ */

