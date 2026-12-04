#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include "old_snapshot.h"



static old_snapshot_t *old_snapshot_create_internal(
    char *id,
    char *wiki,
    char *url,
    char *sha1,
    long *size,
    char *jar
    ) {
    old_snapshot_t *old_snapshot_local_var = malloc(sizeof(old_snapshot_t));
    if (!old_snapshot_local_var) {
        return NULL;
    }
    memset(old_snapshot_local_var, 0, sizeof(old_snapshot_t));
    old_snapshot_local_var->_library_owned = 1;
    old_snapshot_local_var->id = id;
    old_snapshot_local_var->wiki = wiki;
    old_snapshot_local_var->url = url;
    old_snapshot_local_var->sha1 = sha1;
    old_snapshot_local_var->size = size;
    old_snapshot_local_var->jar = jar;
    return old_snapshot_local_var;
}

__attribute__((deprecated)) old_snapshot_t *old_snapshot_create(
    char *id,
    char *wiki,
    char *url,
    char *sha1,
    long *size,
    char *jar
    ) {
    long *size_copy = NULL;
    if (size) {
        size_copy = malloc(sizeof(long));
        if (size_copy) *size_copy = *size;
    }
    old_snapshot_t *result = old_snapshot_create_internal (
        id,
        wiki,
        url,
        sha1,
        size_copy,
        jar
        );
    if (!result) {
        free(size_copy);
    }
    return result;
}

void old_snapshot_free(old_snapshot_t *old_snapshot) {
    if(NULL == old_snapshot){
        return ;
    }
    if(old_snapshot->_library_owned != 1){
        fprintf(stderr, "WARNING: %s() does NOT free objects allocated by the user\n", "old_snapshot_free");
        return ;
    }
    listEntry_t *listEntry;
    if (old_snapshot->id) {
        free(old_snapshot->id);
        old_snapshot->id = NULL;
    }
    if (old_snapshot->wiki) {
        free(old_snapshot->wiki);
        old_snapshot->wiki = NULL;
    }
    if (old_snapshot->url) {
        free(old_snapshot->url);
        old_snapshot->url = NULL;
    }
    if (old_snapshot->sha1) {
        free(old_snapshot->sha1);
        old_snapshot->sha1 = NULL;
    }
    if (old_snapshot->size) {
        free(old_snapshot->size);
        old_snapshot->size = NULL;
    }
    if (old_snapshot->jar) {
        free(old_snapshot->jar);
        old_snapshot->jar = NULL;
    }
    free(old_snapshot);
}

cJSON *old_snapshot_convertToJSON(old_snapshot_t *old_snapshot) {
    cJSON *item = cJSON_CreateObject();

    // old_snapshot->id
    if (!old_snapshot->id) {
        goto fail;
    }
    if(cJSON_AddStringToObject(item, "id", old_snapshot->id) == NULL) {
    goto fail; //String
    }


    // old_snapshot->wiki
    if (!old_snapshot->wiki) {
        goto fail;
    }
    if(cJSON_AddStringToObject(item, "wiki", old_snapshot->wiki) == NULL) {
    goto fail; //String
    }


    // old_snapshot->url
    if (!old_snapshot->url) {
        goto fail;
    }
    if(cJSON_AddStringToObject(item, "url", old_snapshot->url) == NULL) {
    goto fail; //String
    }


    // old_snapshot->sha1
    if (!old_snapshot->sha1) {
        goto fail;
    }
    if(cJSON_AddStringToObject(item, "sha1", old_snapshot->sha1) == NULL) {
    goto fail; //String
    }


    // old_snapshot->size
    if (!old_snapshot->size) {
        goto fail;
    }
    if(cJSON_AddNumberToObject(item, "size", *old_snapshot->size) == NULL) {
    goto fail; //Numeric
    }


    // old_snapshot->jar
    if (!old_snapshot->jar) {
        goto fail;
    }
    if(cJSON_AddStringToObject(item, "jar", old_snapshot->jar) == NULL) {
    goto fail; //String
    }

    return item;
fail:
    if (item) {
        cJSON_Delete(item);
    }
    return NULL;
}

old_snapshot_t *old_snapshot_parseFromJSON(cJSON *old_snapshotJSON){

    old_snapshot_t *old_snapshot_local_var = NULL;

    char *id_local_str = NULL;

    char *wiki_local_str = NULL;

    char *url_local_str = NULL;

    char *sha1_local_str = NULL;

    // define the local variable for old_snapshot->size
    long *size_local_var = NULL;

    char *jar_local_str = NULL;

    // old_snapshot->id
    cJSON *id = cJSON_GetObjectItemCaseSensitive(old_snapshotJSON, "id");
    if (cJSON_IsNull(id)) {
        id = NULL;
    }
    if (!id) {
        goto end;
    }

    
    if(!cJSON_IsString(id))
    {
    goto end; //String
    }

    // old_snapshot->wiki
    cJSON *wiki = cJSON_GetObjectItemCaseSensitive(old_snapshotJSON, "wiki");
    if (cJSON_IsNull(wiki)) {
        wiki = NULL;
    }
    if (!wiki) {
        goto end;
    }

    
    if(!cJSON_IsString(wiki))
    {
    goto end; //String
    }

    // old_snapshot->url
    cJSON *url = cJSON_GetObjectItemCaseSensitive(old_snapshotJSON, "url");
    if (cJSON_IsNull(url)) {
        url = NULL;
    }
    if (!url) {
        goto end;
    }

    
    if(!cJSON_IsString(url))
    {
    goto end; //String
    }

    // old_snapshot->sha1
    cJSON *sha1 = cJSON_GetObjectItemCaseSensitive(old_snapshotJSON, "sha1");
    if (cJSON_IsNull(sha1)) {
        sha1 = NULL;
    }
    if (!sha1) {
        goto end;
    }

    
    if(!cJSON_IsString(sha1))
    {
    goto end; //String
    }

    // old_snapshot->size
    cJSON *size = cJSON_GetObjectItemCaseSensitive(old_snapshotJSON, "size");
    if (cJSON_IsNull(size)) {
        size = NULL;
    }
    if (!size) {
        goto end;
    }

    
    if(!cJSON_IsNumber(size))
    {
    goto end; //Numeric
    }
    size_local_var = malloc(sizeof(long));
    if(!size_local_var)
    {
        goto end;
    }
    *size_local_var = size->valuedouble;

    // old_snapshot->jar
    cJSON *jar = cJSON_GetObjectItemCaseSensitive(old_snapshotJSON, "jar");
    if (cJSON_IsNull(jar)) {
        jar = NULL;
    }
    if (!jar) {
        goto end;
    }

    
    if(!cJSON_IsString(jar))
    {
    goto end; //String
    }


    if (id && !cJSON_IsNull(id)) id_local_str = strdup(id->valuestring);
    if (wiki && !cJSON_IsNull(wiki)) wiki_local_str = strdup(wiki->valuestring);
    if (url && !cJSON_IsNull(url)) url_local_str = strdup(url->valuestring);
    if (sha1 && !cJSON_IsNull(sha1)) sha1_local_str = strdup(sha1->valuestring);
    if (jar && !cJSON_IsNull(jar)) jar_local_str = strdup(jar->valuestring);

    old_snapshot_local_var = old_snapshot_create_internal (
        id_local_str,
        wiki_local_str,
        url_local_str,
        sha1_local_str,
        size_local_var,
        jar_local_str
        );

    if (!old_snapshot_local_var) {
        goto end;
    }

    return old_snapshot_local_var;
end:
    if (id_local_str) {
        free(id_local_str);
        id_local_str = NULL;
    }
    if (wiki_local_str) {
        free(wiki_local_str);
        wiki_local_str = NULL;
    }
    if (url_local_str) {
        free(url_local_str);
        url_local_str = NULL;
    }
    if (sha1_local_str) {
        free(sha1_local_str);
        sha1_local_str = NULL;
    }
    if (size_local_var) {
        free(size_local_var);
        size_local_var = NULL;
    }
    if (jar_local_str) {
        free(jar_local_str);
        jar_local_str = NULL;
    }
    return NULL;

}
