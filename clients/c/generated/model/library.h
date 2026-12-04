/*
 * library.h
 *
 * Library dependency of the Minecraft version. Legacy fields such as &#x60;natives&#x60;, &#x60;extract&#x60; and &#x60;rules&#x60; vary between versions and are kept loosely typed.
 */

#ifndef _library_H_
#define _library_H_

#include <string.h>
#include "../external/cJSON.h"
#include "../include/list.h"
#include "../include/keyValuePair.h"
#include "../include/binary.h"

typedef struct library_t library_t;

#include "any_type.h"



typedef struct library_t {
    char *name; // string
    list_t* downloads; //map
    list_t* natives; //map
    list_t* extract; //map
    list_t *rules; //primitive container

    int _library_owned; // Is the library responsible for freeing this object?
} library_t;

__attribute__((deprecated)) library_t *library_create(
    char *name,
    list_t* downloads,
    list_t* natives,
    list_t* extract,
    list_t *rules
);

void library_free(library_t *library);

library_t *library_parseFromJSON(cJSON *libraryJSON);

cJSON *library_convertToJSON(library_t *library);

#endif /* _library_H_ */

