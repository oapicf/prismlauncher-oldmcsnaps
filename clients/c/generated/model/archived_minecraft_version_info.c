#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include "archived_minecraft_version_info.h"



static archived_minecraft_version_info_t *archived_minecraft_version_info_create_internal(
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
    ) {
    archived_minecraft_version_info_t *archived_minecraft_version_info_local_var = malloc(sizeof(archived_minecraft_version_info_t));
    if (!archived_minecraft_version_info_local_var) {
        return NULL;
    }
    memset(archived_minecraft_version_info_local_var, 0, sizeof(archived_minecraft_version_info_t));
    archived_minecraft_version_info_local_var->_library_owned = 1;
    archived_minecraft_version_info_local_var->id = id;
    archived_minecraft_version_info_local_var->type = type;
    archived_minecraft_version_info_local_var->time = time;
    archived_minecraft_version_info_local_var->release_time = release_time;
    archived_minecraft_version_info_local_var->assets = assets;
    archived_minecraft_version_info_local_var->asset_index = asset_index;
    archived_minecraft_version_info_local_var->main_class = main_class;
    archived_minecraft_version_info_local_var->minecraft_arguments = minecraft_arguments;
    archived_minecraft_version_info_local_var->minimum_launcher_version = minimum_launcher_version;
    archived_minecraft_version_info_local_var->libraries = libraries;
    return archived_minecraft_version_info_local_var;
}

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
    ) {
    int *minimum_launcher_version_copy = NULL;
    if (minimum_launcher_version) {
        minimum_launcher_version_copy = malloc(sizeof(int));
        if (minimum_launcher_version_copy) *minimum_launcher_version_copy = *minimum_launcher_version;
    }
    archived_minecraft_version_info_t *result = archived_minecraft_version_info_create_internal (
        id,
        type,
        time,
        release_time,
        assets,
        asset_index,
        main_class,
        minecraft_arguments,
        minimum_launcher_version_copy,
        libraries
        );
    if (!result) {
        free(minimum_launcher_version_copy);
    }
    return result;
}

void archived_minecraft_version_info_free(archived_minecraft_version_info_t *archived_minecraft_version_info) {
    if(NULL == archived_minecraft_version_info){
        return ;
    }
    if(archived_minecraft_version_info->_library_owned != 1){
        fprintf(stderr, "WARNING: %s() does NOT free objects allocated by the user\n", "archived_minecraft_version_info_free");
        return ;
    }
    listEntry_t *listEntry;
    if (archived_minecraft_version_info->id) {
        free(archived_minecraft_version_info->id);
        archived_minecraft_version_info->id = NULL;
    }
    if (archived_minecraft_version_info->type) {
        free(archived_minecraft_version_info->type);
        archived_minecraft_version_info->type = NULL;
    }
    if (archived_minecraft_version_info->time) {
        free(archived_minecraft_version_info->time);
        archived_minecraft_version_info->time = NULL;
    }
    if (archived_minecraft_version_info->release_time) {
        free(archived_minecraft_version_info->release_time);
        archived_minecraft_version_info->release_time = NULL;
    }
    if (archived_minecraft_version_info->assets) {
        free(archived_minecraft_version_info->assets);
        archived_minecraft_version_info->assets = NULL;
    }
    if (archived_minecraft_version_info->asset_index) {
        asset_index_free(archived_minecraft_version_info->asset_index);
        archived_minecraft_version_info->asset_index = NULL;
    }
    if (archived_minecraft_version_info->main_class) {
        free(archived_minecraft_version_info->main_class);
        archived_minecraft_version_info->main_class = NULL;
    }
    if (archived_minecraft_version_info->minecraft_arguments) {
        free(archived_minecraft_version_info->minecraft_arguments);
        archived_minecraft_version_info->minecraft_arguments = NULL;
    }
    if (archived_minecraft_version_info->minimum_launcher_version) {
        free(archived_minecraft_version_info->minimum_launcher_version);
        archived_minecraft_version_info->minimum_launcher_version = NULL;
    }
    if (archived_minecraft_version_info->libraries) {
        list_ForEach(listEntry, archived_minecraft_version_info->libraries) {
            library_free(listEntry->data);
        }
        list_freeList(archived_minecraft_version_info->libraries);
        archived_minecraft_version_info->libraries = NULL;
    }
    free(archived_minecraft_version_info);
}

cJSON *archived_minecraft_version_info_convertToJSON(archived_minecraft_version_info_t *archived_minecraft_version_info) {
    cJSON *item = cJSON_CreateObject();

    // archived_minecraft_version_info->id
    if(archived_minecraft_version_info->id) {
    if(cJSON_AddStringToObject(item, "id", archived_minecraft_version_info->id) == NULL) {
    goto fail; //String
    }
    }


    // archived_minecraft_version_info->type
    if(archived_minecraft_version_info->type) {
    if(cJSON_AddStringToObject(item, "type", archived_minecraft_version_info->type) == NULL) {
    goto fail; //String
    }
    }


    // archived_minecraft_version_info->time
    if(archived_minecraft_version_info->time) {
    if(cJSON_AddStringToObject(item, "time", archived_minecraft_version_info->time) == NULL) {
    goto fail; //String
    }
    }


    // archived_minecraft_version_info->release_time
    if(archived_minecraft_version_info->release_time) {
    if(cJSON_AddStringToObject(item, "releaseTime", archived_minecraft_version_info->release_time) == NULL) {
    goto fail; //String
    }
    }


    // archived_minecraft_version_info->assets
    if(archived_minecraft_version_info->assets) {
    if(cJSON_AddStringToObject(item, "assets", archived_minecraft_version_info->assets) == NULL) {
    goto fail; //String
    }
    }


    // archived_minecraft_version_info->asset_index
    if(archived_minecraft_version_info->asset_index) {
    cJSON *asset_index_local_JSON = asset_index_convertToJSON(archived_minecraft_version_info->asset_index);
    if(asset_index_local_JSON == NULL) {
        goto fail; // custom
    }
    cJSON_AddItemToObject(item, "assetIndex", asset_index_local_JSON);
    if(item->child == NULL) {
        goto fail;
    }
    }


    // archived_minecraft_version_info->main_class
    if(archived_minecraft_version_info->main_class) {
    if(cJSON_AddStringToObject(item, "mainClass", archived_minecraft_version_info->main_class) == NULL) {
    goto fail; //String
    }
    }


    // archived_minecraft_version_info->minecraft_arguments
    if(archived_minecraft_version_info->minecraft_arguments) {
    if(cJSON_AddStringToObject(item, "minecraftArguments", archived_minecraft_version_info->minecraft_arguments) == NULL) {
    goto fail; //String
    }
    }


    // archived_minecraft_version_info->minimum_launcher_version
    if(archived_minecraft_version_info->minimum_launcher_version) {
    if(cJSON_AddNumberToObject(item, "minimumLauncherVersion", *archived_minecraft_version_info->minimum_launcher_version) == NULL) {
    goto fail; //Numeric
    }
    }


    // archived_minecraft_version_info->libraries
    if(archived_minecraft_version_info->libraries) {
    cJSON *libraries = cJSON_AddArrayToObject(item, "libraries");
    if(libraries == NULL) {
    goto fail; //nonprimitive container
    }

    listEntry_t *librariesListEntry;
    if (archived_minecraft_version_info->libraries) {
    list_ForEach(librariesListEntry, archived_minecraft_version_info->libraries) {
    cJSON *itemLocal = library_convertToJSON(librariesListEntry->data);
    if(itemLocal == NULL) {
    goto fail;
    }
    cJSON_AddItemToArray(libraries, itemLocal);
    }
    }
    }

    return item;
fail:
    if (item) {
        cJSON_Delete(item);
    }
    return NULL;
}

archived_minecraft_version_info_t *archived_minecraft_version_info_parseFromJSON(cJSON *archived_minecraft_version_infoJSON){

    archived_minecraft_version_info_t *archived_minecraft_version_info_local_var = NULL;

    char *id_local_str = NULL;

    char *type_local_str = NULL;

    char *time_local_str = NULL;

    char *release_time_local_str = NULL;

    char *assets_local_str = NULL;

    // define the local variable for archived_minecraft_version_info->asset_index
    asset_index_t *asset_index_local_nonprim = NULL;

    char *main_class_local_str = NULL;

    char *minecraft_arguments_local_str = NULL;

    // define the local variable for archived_minecraft_version_info->minimum_launcher_version
    int *minimum_launcher_version_local_var = NULL;

    // define the local list for archived_minecraft_version_info->libraries
    list_t *librariesList = NULL;

    // archived_minecraft_version_info->id
    cJSON *id = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "id");
    if (cJSON_IsNull(id)) {
        id = NULL;
    }
    if (id) { 
    if(!cJSON_IsString(id) && !cJSON_IsNull(id))
    {
    goto end; //String
    }
    }

    // archived_minecraft_version_info->type
    cJSON *type = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "type");
    if (cJSON_IsNull(type)) {
        type = NULL;
    }
    if (type) { 
    if(!cJSON_IsString(type) && !cJSON_IsNull(type))
    {
    goto end; //String
    }
    }

    // archived_minecraft_version_info->time
    cJSON *time = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "time");
    if (cJSON_IsNull(time)) {
        time = NULL;
    }
    if (time) { 
    if(!cJSON_IsString(time) && !cJSON_IsNull(time))
    {
    goto end; //String
    }
    }

    // archived_minecraft_version_info->release_time
    cJSON *release_time = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "releaseTime");
    if (cJSON_IsNull(release_time)) {
        release_time = NULL;
    }
    if (release_time) { 
    if(!cJSON_IsString(release_time) && !cJSON_IsNull(release_time))
    {
    goto end; //String
    }
    }

    // archived_minecraft_version_info->assets
    cJSON *assets = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "assets");
    if (cJSON_IsNull(assets)) {
        assets = NULL;
    }
    if (assets) { 
    if(!cJSON_IsString(assets) && !cJSON_IsNull(assets))
    {
    goto end; //String
    }
    }

    // archived_minecraft_version_info->asset_index
    cJSON *asset_index = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "assetIndex");
    if (cJSON_IsNull(asset_index)) {
        asset_index = NULL;
    }
    if (asset_index) { 
    asset_index_local_nonprim = asset_index_parseFromJSON(asset_index); //custom
    }

    // archived_minecraft_version_info->main_class
    cJSON *main_class = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "mainClass");
    if (cJSON_IsNull(main_class)) {
        main_class = NULL;
    }
    if (main_class) { 
    if(!cJSON_IsString(main_class) && !cJSON_IsNull(main_class))
    {
    goto end; //String
    }
    }

    // archived_minecraft_version_info->minecraft_arguments
    cJSON *minecraft_arguments = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "minecraftArguments");
    if (cJSON_IsNull(minecraft_arguments)) {
        minecraft_arguments = NULL;
    }
    if (minecraft_arguments) { 
    if(!cJSON_IsString(minecraft_arguments) && !cJSON_IsNull(minecraft_arguments))
    {
    goto end; //String
    }
    }

    // archived_minecraft_version_info->minimum_launcher_version
    cJSON *minimum_launcher_version = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "minimumLauncherVersion");
    if (cJSON_IsNull(minimum_launcher_version)) {
        minimum_launcher_version = NULL;
    }
    if (minimum_launcher_version) { 
    if(!cJSON_IsNumber(minimum_launcher_version))
    {
    goto end; //Numeric
    }
    minimum_launcher_version_local_var = malloc(sizeof(int));
    if(!minimum_launcher_version_local_var)
    {
        goto end;
    }
    *minimum_launcher_version_local_var = minimum_launcher_version->valuedouble;
    }

    // archived_minecraft_version_info->libraries
    cJSON *libraries = cJSON_GetObjectItemCaseSensitive(archived_minecraft_version_infoJSON, "libraries");
    if (cJSON_IsNull(libraries)) {
        libraries = NULL;
    }
    if (libraries) { 
    cJSON *libraries_local_nonprimitive = NULL;
    if(!cJSON_IsArray(libraries)){
        goto end; //nonprimitive container
    }

    librariesList = list_createList();

    cJSON_ArrayForEach(libraries_local_nonprimitive,libraries )
    {
        if(!cJSON_IsObject(libraries_local_nonprimitive)){
            goto end;
        }
        library_t *librariesItem = library_parseFromJSON(libraries_local_nonprimitive);

        list_addElement(librariesList, librariesItem);
    }
    }


    if (id && !cJSON_IsNull(id)) id_local_str = strdup(id->valuestring);
    if (type && !cJSON_IsNull(type)) type_local_str = strdup(type->valuestring);
    if (time && !cJSON_IsNull(time)) time_local_str = strdup(time->valuestring);
    if (release_time && !cJSON_IsNull(release_time)) release_time_local_str = strdup(release_time->valuestring);
    if (assets && !cJSON_IsNull(assets)) assets_local_str = strdup(assets->valuestring);
    if (main_class && !cJSON_IsNull(main_class)) main_class_local_str = strdup(main_class->valuestring);
    if (minecraft_arguments && !cJSON_IsNull(minecraft_arguments)) minecraft_arguments_local_str = strdup(minecraft_arguments->valuestring);

    archived_minecraft_version_info_local_var = archived_minecraft_version_info_create_internal (
        id_local_str,
        type_local_str,
        time_local_str,
        release_time_local_str,
        assets_local_str,
        asset_index ? asset_index_local_nonprim : NULL,
        main_class_local_str,
        minecraft_arguments_local_str,
        minimum_launcher_version_local_var,
        libraries ? librariesList : NULL
        );

    if (!archived_minecraft_version_info_local_var) {
        goto end;
    }

    return archived_minecraft_version_info_local_var;
end:
    if (id_local_str) {
        free(id_local_str);
        id_local_str = NULL;
    }
    if (type_local_str) {
        free(type_local_str);
        type_local_str = NULL;
    }
    if (time_local_str) {
        free(time_local_str);
        time_local_str = NULL;
    }
    if (release_time_local_str) {
        free(release_time_local_str);
        release_time_local_str = NULL;
    }
    if (assets_local_str) {
        free(assets_local_str);
        assets_local_str = NULL;
    }
    if (asset_index_local_nonprim) {
        asset_index_free(asset_index_local_nonprim);
        asset_index_local_nonprim = NULL;
    }
    if (main_class_local_str) {
        free(main_class_local_str);
        main_class_local_str = NULL;
    }
    if (minecraft_arguments_local_str) {
        free(minecraft_arguments_local_str);
        minecraft_arguments_local_str = NULL;
    }
    if (minimum_launcher_version_local_var) {
        free(minimum_launcher_version_local_var);
        minimum_launcher_version_local_var = NULL;
    }
    if (librariesList) {
        listEntry_t *listEntry = NULL;
        list_ForEach(listEntry, librariesList) {
            library_free(listEntry->data);
            listEntry->data = NULL;
        }
        list_freeList(librariesList);
        librariesList = NULL;
    }
    return NULL;

}
