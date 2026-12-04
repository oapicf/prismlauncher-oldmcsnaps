#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include "asset_index.h"



static asset_index_t *asset_index_create_internal(
    char *id,
    char *sha1,
    long *size,
    long *total_size,
    char *url
    ) {
    asset_index_t *asset_index_local_var = malloc(sizeof(asset_index_t));
    if (!asset_index_local_var) {
        return NULL;
    }
    memset(asset_index_local_var, 0, sizeof(asset_index_t));
    asset_index_local_var->_library_owned = 1;
    asset_index_local_var->id = id;
    asset_index_local_var->sha1 = sha1;
    asset_index_local_var->size = size;
    asset_index_local_var->total_size = total_size;
    asset_index_local_var->url = url;
    return asset_index_local_var;
}

__attribute__((deprecated)) asset_index_t *asset_index_create(
    char *id,
    char *sha1,
    long *size,
    long *total_size,
    char *url
    ) {
    long *size_copy = NULL;
    if (size) {
        size_copy = malloc(sizeof(long));
        if (size_copy) *size_copy = *size;
    }
    long *total_size_copy = NULL;
    if (total_size) {
        total_size_copy = malloc(sizeof(long));
        if (total_size_copy) *total_size_copy = *total_size;
    }
    asset_index_t *result = asset_index_create_internal (
        id,
        sha1,
        size_copy,
        total_size_copy,
        url
        );
    if (!result) {
        free(size_copy);
        free(total_size_copy);
    }
    return result;
}

void asset_index_free(asset_index_t *asset_index) {
    if(NULL == asset_index){
        return ;
    }
    if(asset_index->_library_owned != 1){
        fprintf(stderr, "WARNING: %s() does NOT free objects allocated by the user\n", "asset_index_free");
        return ;
    }
    listEntry_t *listEntry;
    if (asset_index->id) {
        free(asset_index->id);
        asset_index->id = NULL;
    }
    if (asset_index->sha1) {
        free(asset_index->sha1);
        asset_index->sha1 = NULL;
    }
    if (asset_index->size) {
        free(asset_index->size);
        asset_index->size = NULL;
    }
    if (asset_index->total_size) {
        free(asset_index->total_size);
        asset_index->total_size = NULL;
    }
    if (asset_index->url) {
        free(asset_index->url);
        asset_index->url = NULL;
    }
    free(asset_index);
}

cJSON *asset_index_convertToJSON(asset_index_t *asset_index) {
    cJSON *item = cJSON_CreateObject();

    // asset_index->id
    if(asset_index->id) {
    if(cJSON_AddStringToObject(item, "id", asset_index->id) == NULL) {
    goto fail; //String
    }
    }


    // asset_index->sha1
    if(asset_index->sha1) {
    if(cJSON_AddStringToObject(item, "sha1", asset_index->sha1) == NULL) {
    goto fail; //String
    }
    }


    // asset_index->size
    if(asset_index->size) {
    if(cJSON_AddNumberToObject(item, "size", *asset_index->size) == NULL) {
    goto fail; //Numeric
    }
    }


    // asset_index->total_size
    if(asset_index->total_size) {
    if(cJSON_AddNumberToObject(item, "totalSize", *asset_index->total_size) == NULL) {
    goto fail; //Numeric
    }
    }


    // asset_index->url
    if(asset_index->url) {
    if(cJSON_AddStringToObject(item, "url", asset_index->url) == NULL) {
    goto fail; //String
    }
    }

    return item;
fail:
    if (item) {
        cJSON_Delete(item);
    }
    return NULL;
}

asset_index_t *asset_index_parseFromJSON(cJSON *asset_indexJSON){

    asset_index_t *asset_index_local_var = NULL;

    char *id_local_str = NULL;

    char *sha1_local_str = NULL;

    // define the local variable for asset_index->size
    long *size_local_var = NULL;

    // define the local variable for asset_index->total_size
    long *total_size_local_var = NULL;

    char *url_local_str = NULL;

    // asset_index->id
    cJSON *id = cJSON_GetObjectItemCaseSensitive(asset_indexJSON, "id");
    if (cJSON_IsNull(id)) {
        id = NULL;
    }
    if (id) { 
    if(!cJSON_IsString(id) && !cJSON_IsNull(id))
    {
    goto end; //String
    }
    }

    // asset_index->sha1
    cJSON *sha1 = cJSON_GetObjectItemCaseSensitive(asset_indexJSON, "sha1");
    if (cJSON_IsNull(sha1)) {
        sha1 = NULL;
    }
    if (sha1) { 
    if(!cJSON_IsString(sha1) && !cJSON_IsNull(sha1))
    {
    goto end; //String
    }
    }

    // asset_index->size
    cJSON *size = cJSON_GetObjectItemCaseSensitive(asset_indexJSON, "size");
    if (cJSON_IsNull(size)) {
        size = NULL;
    }
    if (size) { 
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
    }

    // asset_index->total_size
    cJSON *total_size = cJSON_GetObjectItemCaseSensitive(asset_indexJSON, "totalSize");
    if (cJSON_IsNull(total_size)) {
        total_size = NULL;
    }
    if (total_size) { 
    if(!cJSON_IsNumber(total_size))
    {
    goto end; //Numeric
    }
    total_size_local_var = malloc(sizeof(long));
    if(!total_size_local_var)
    {
        goto end;
    }
    *total_size_local_var = total_size->valuedouble;
    }

    // asset_index->url
    cJSON *url = cJSON_GetObjectItemCaseSensitive(asset_indexJSON, "url");
    if (cJSON_IsNull(url)) {
        url = NULL;
    }
    if (url) { 
    if(!cJSON_IsString(url) && !cJSON_IsNull(url))
    {
    goto end; //String
    }
    }


    if (id && !cJSON_IsNull(id)) id_local_str = strdup(id->valuestring);
    if (sha1 && !cJSON_IsNull(sha1)) sha1_local_str = strdup(sha1->valuestring);
    if (url && !cJSON_IsNull(url)) url_local_str = strdup(url->valuestring);

    asset_index_local_var = asset_index_create_internal (
        id_local_str,
        sha1_local_str,
        size_local_var,
        total_size_local_var,
        url_local_str
        );

    if (!asset_index_local_var) {
        goto end;
    }

    return asset_index_local_var;
end:
    if (id_local_str) {
        free(id_local_str);
        id_local_str = NULL;
    }
    if (sha1_local_str) {
        free(sha1_local_str);
        sha1_local_str = NULL;
    }
    if (size_local_var) {
        free(size_local_var);
        size_local_var = NULL;
    }
    if (total_size_local_var) {
        free(total_size_local_var);
        total_size_local_var = NULL;
    }
    if (url_local_str) {
        free(url_local_str);
        url_local_str = NULL;
    }
    return NULL;

}
