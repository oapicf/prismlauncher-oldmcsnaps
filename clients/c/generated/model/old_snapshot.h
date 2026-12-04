/*
 * old_snapshot.h
 *
 * 
 */

#ifndef _old_snapshot_H_
#define _old_snapshot_H_

#include <string.h>
#include "../external/cJSON.h"
#include "../include/list.h"
#include "../include/keyValuePair.h"
#include "../include/binary.h"

typedef struct old_snapshot_t old_snapshot_t;




typedef struct old_snapshot_t {
    char *id; // string
    char *wiki; // string
    char *url; // string
    char *sha1; // string
    long *size; //numeric
    char *jar; // string

    int _library_owned; // Is the library responsible for freeing this object?
} old_snapshot_t;

__attribute__((deprecated)) old_snapshot_t *old_snapshot_create(
    char *id,
    char *wiki,
    char *url,
    char *sha1,
    long *size,
    char *jar
);

void old_snapshot_free(old_snapshot_t *old_snapshot);

old_snapshot_t *old_snapshot_parseFromJSON(cJSON *old_snapshotJSON);

cJSON *old_snapshot_convertToJSON(old_snapshot_t *old_snapshot);

#endif /* _old_snapshot_H_ */

