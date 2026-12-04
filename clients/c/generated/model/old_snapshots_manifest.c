#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include "old_snapshots_manifest.h"



static old_snapshots_manifest_t *old_snapshots_manifest_create_internal(
    list_t *old_snapshots
    ) {
    old_snapshots_manifest_t *old_snapshots_manifest_local_var = malloc(sizeof(old_snapshots_manifest_t));
    if (!old_snapshots_manifest_local_var) {
        return NULL;
    }
    memset(old_snapshots_manifest_local_var, 0, sizeof(old_snapshots_manifest_t));
    old_snapshots_manifest_local_var->_library_owned = 1;
    old_snapshots_manifest_local_var->old_snapshots = old_snapshots;
    return old_snapshots_manifest_local_var;
}

__attribute__((deprecated)) old_snapshots_manifest_t *old_snapshots_manifest_create(
    list_t *old_snapshots
    ) {
    old_snapshots_manifest_t *result = old_snapshots_manifest_create_internal (
        old_snapshots
        );
    if (!result) {
    }
    return result;
}

void old_snapshots_manifest_free(old_snapshots_manifest_t *old_snapshots_manifest) {
    if(NULL == old_snapshots_manifest){
        return ;
    }
    if(old_snapshots_manifest->_library_owned != 1){
        fprintf(stderr, "WARNING: %s() does NOT free objects allocated by the user\n", "old_snapshots_manifest_free");
        return ;
    }
    listEntry_t *listEntry;
    if (old_snapshots_manifest->old_snapshots) {
        list_ForEach(listEntry, old_snapshots_manifest->old_snapshots) {
            old_snapshot_free(listEntry->data);
        }
        list_freeList(old_snapshots_manifest->old_snapshots);
        old_snapshots_manifest->old_snapshots = NULL;
    }
    free(old_snapshots_manifest);
}

cJSON *old_snapshots_manifest_convertToJSON(old_snapshots_manifest_t *old_snapshots_manifest) {
    cJSON *item = cJSON_CreateObject();

    // old_snapshots_manifest->old_snapshots
    if (!old_snapshots_manifest->old_snapshots) {
        goto fail;
    }
    cJSON *old_snapshots = cJSON_AddArrayToObject(item, "old_snapshots");
    if(old_snapshots == NULL) {
    goto fail; //nonprimitive container
    }

    listEntry_t *old_snapshotsListEntry;
    if (old_snapshots_manifest->old_snapshots) {
    list_ForEach(old_snapshotsListEntry, old_snapshots_manifest->old_snapshots) {
    cJSON *itemLocal = old_snapshot_convertToJSON(old_snapshotsListEntry->data);
    if(itemLocal == NULL) {
    goto fail;
    }
    cJSON_AddItemToArray(old_snapshots, itemLocal);
    }
    }

    return item;
fail:
    if (item) {
        cJSON_Delete(item);
    }
    return NULL;
}

old_snapshots_manifest_t *old_snapshots_manifest_parseFromJSON(cJSON *old_snapshots_manifestJSON){

    old_snapshots_manifest_t *old_snapshots_manifest_local_var = NULL;

    // define the local list for old_snapshots_manifest->old_snapshots
    list_t *old_snapshotsList = NULL;

    // old_snapshots_manifest->old_snapshots
    cJSON *old_snapshots = cJSON_GetObjectItemCaseSensitive(old_snapshots_manifestJSON, "old_snapshots");
    if (cJSON_IsNull(old_snapshots)) {
        old_snapshots = NULL;
    }
    if (!old_snapshots) {
        goto end;
    }

    
    cJSON *old_snapshots_local_nonprimitive = NULL;
    if(!cJSON_IsArray(old_snapshots)){
        goto end; //nonprimitive container
    }

    old_snapshotsList = list_createList();

    cJSON_ArrayForEach(old_snapshots_local_nonprimitive,old_snapshots )
    {
        if(!cJSON_IsObject(old_snapshots_local_nonprimitive)){
            goto end;
        }
        old_snapshot_t *old_snapshotsItem = old_snapshot_parseFromJSON(old_snapshots_local_nonprimitive);

        list_addElement(old_snapshotsList, old_snapshotsItem);
    }



    old_snapshots_manifest_local_var = old_snapshots_manifest_create_internal (
        old_snapshotsList
        );

    if (!old_snapshots_manifest_local_var) {
        goto end;
    }

    return old_snapshots_manifest_local_var;
end:
    if (old_snapshotsList) {
        listEntry_t *listEntry = NULL;
        list_ForEach(listEntry, old_snapshotsList) {
            old_snapshot_free(listEntry->data);
            listEntry->data = NULL;
        }
        list_freeList(old_snapshotsList);
        old_snapshotsList = NULL;
    }
    return NULL;

}
