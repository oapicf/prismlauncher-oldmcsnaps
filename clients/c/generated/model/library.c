#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include "library.h"



static library_t *library_create_internal(
    char *name,
    list_t* downloads,
    list_t* natives,
    list_t* extract,
    list_t *rules
    ) {
    library_t *library_local_var = malloc(sizeof(library_t));
    if (!library_local_var) {
        return NULL;
    }
    memset(library_local_var, 0, sizeof(library_t));
    library_local_var->_library_owned = 1;
    library_local_var->name = name;
    library_local_var->downloads = downloads;
    library_local_var->natives = natives;
    library_local_var->extract = extract;
    library_local_var->rules = rules;
    return library_local_var;
}

__attribute__((deprecated)) library_t *library_create(
    char *name,
    list_t* downloads,
    list_t* natives,
    list_t* extract,
    list_t *rules
    ) {
    library_t *result = library_create_internal (
        name,
        downloads,
        natives,
        extract,
        rules
        );
    if (!result) {
    }
    return result;
}

void library_free(library_t *library) {
    if(NULL == library){
        return ;
    }
    if(library->_library_owned != 1){
        fprintf(stderr, "WARNING: %s() does NOT free objects allocated by the user\n", "library_free");
        return ;
    }
    listEntry_t *listEntry;
    if (library->name) {
        free(library->name);
        library->name = NULL;
    }
    if (library->downloads) {
        list_ForEach(listEntry, library->downloads) {
            keyValuePair_t *localKeyValue = listEntry->data;
            free (localKeyValue->key);
            free (localKeyValue->value);
            keyValuePair_free(localKeyValue);
        }
        list_freeList(library->downloads);
        library->downloads = NULL;
    }
    if (library->natives) {
        list_ForEach(listEntry, library->natives) {
            keyValuePair_t *localKeyValue = listEntry->data;
            free (localKeyValue->key);
            free (localKeyValue->value);
            keyValuePair_free(localKeyValue);
        }
        list_freeList(library->natives);
        library->natives = NULL;
    }
    if (library->extract) {
        list_ForEach(listEntry, library->extract) {
            keyValuePair_t *localKeyValue = listEntry->data;
            free (localKeyValue->key);
            free (localKeyValue->value);
            keyValuePair_free(localKeyValue);
        }
        list_freeList(library->extract);
        library->extract = NULL;
    }
    if (library->rules) {
        list_ForEach(listEntry, library->rules) {
            free(listEntry->data);
        }
        list_freeList(library->rules);
        library->rules = NULL;
    }
    free(library);
}

cJSON *library_convertToJSON(library_t *library) {
    cJSON *item = cJSON_CreateObject();

    // library->name
    if(library->name) {
    if(cJSON_AddStringToObject(item, "name", library->name) == NULL) {
    goto fail; //String
    }
    }


    // library->downloads
    if(library->downloads) {
    cJSON *downloads = cJSON_AddObjectToObject(item, "downloads");
    if(downloads == NULL) {
        goto fail; //primitive map container
    }
    cJSON *localMapObject = downloads;
    listEntry_t *downloadsListEntry;
    if (library->downloads) {
    list_ForEach(downloadsListEntry, library->downloads) {
        keyValuePair_t *localKeyValue = downloadsListEntry->data;
    }
    }
    }


    // library->natives
    if(library->natives) {
    cJSON *natives = cJSON_AddObjectToObject(item, "natives");
    if(natives == NULL) {
        goto fail; //primitive map container
    }
    cJSON *localMapObject = natives;
    listEntry_t *nativesListEntry;
    if (library->natives) {
    list_ForEach(nativesListEntry, library->natives) {
        keyValuePair_t *localKeyValue = nativesListEntry->data;
        if(cJSON_AddStringToObject(localMapObject, localKeyValue->key, localKeyValue->value) == NULL)
        {
            goto fail;
        }
    }
    }
    }


    // library->extract
    if(library->extract) {
    cJSON *extract = cJSON_AddObjectToObject(item, "extract");
    if(extract == NULL) {
        goto fail; //primitive map container
    }
    cJSON *localMapObject = extract;
    listEntry_t *extractListEntry;
    if (library->extract) {
    list_ForEach(extractListEntry, library->extract) {
        keyValuePair_t *localKeyValue = extractListEntry->data;
    }
    }
    }


    // library->rules
    if(library->rules) {
    cJSON *rules = cJSON_AddArrayToObject(item, "rules");
    if(rules == NULL) {
        goto fail; //primitive container
    }

    listEntry_t *rulesListEntry;
    list_ForEach(rulesListEntry, library->rules) {
    }
    }

    return item;
fail:
    if (item) {
        cJSON_Delete(item);
    }
    return NULL;
}

library_t *library_parseFromJSON(cJSON *libraryJSON){

    library_t *library_local_var = NULL;

    char *name_local_str = NULL;

    // define the local map for library->downloads
    list_t *downloadsList = NULL;

    // define the local map for library->natives
    list_t *nativesList = NULL;

    // define the local map for library->extract
    list_t *extractList = NULL;

    // define the local list for library->rules
    list_t *rulesList = NULL;

    // library->name
    cJSON *name = cJSON_GetObjectItemCaseSensitive(libraryJSON, "name");
    if (cJSON_IsNull(name)) {
        name = NULL;
    }
    if (name) { 
    if(!cJSON_IsString(name) && !cJSON_IsNull(name))
    {
    goto end; //String
    }
    }

    // library->downloads
    cJSON *downloads = cJSON_GetObjectItemCaseSensitive(libraryJSON, "downloads");
    if (cJSON_IsNull(downloads)) {
        downloads = NULL;
    }
    if (downloads) { 
    cJSON *downloads_local_map = NULL;
    if(!cJSON_IsObject(downloads) && !cJSON_IsNull(downloads))
    {
        goto end;//primitive map container
    }
    if(cJSON_IsObject(downloads))
    {
        downloadsList = list_createList();
        keyValuePair_t *localMapKeyPair;
        cJSON_ArrayForEach(downloads_local_map, downloads)
        {
            cJSON *localMapObject = downloads_local_map;
            list_addElement(downloadsList , localMapKeyPair);
        }
    }
    }

    // library->natives
    cJSON *natives = cJSON_GetObjectItemCaseSensitive(libraryJSON, "natives");
    if (cJSON_IsNull(natives)) {
        natives = NULL;
    }
    if (natives) { 
    cJSON *natives_local_map = NULL;
    if(!cJSON_IsObject(natives) && !cJSON_IsNull(natives))
    {
        goto end;//primitive map container
    }
    if(cJSON_IsObject(natives))
    {
        nativesList = list_createList();
        keyValuePair_t *localMapKeyPair;
        cJSON_ArrayForEach(natives_local_map, natives)
        {
            cJSON *localMapObject = natives_local_map;
            if(!cJSON_IsString(localMapObject))
            {
                goto end;
            }
            localMapKeyPair = keyValuePair_create(strdup(localMapObject->string),strdup(localMapObject->valuestring));
            list_addElement(nativesList , localMapKeyPair);
        }
    }
    }

    // library->extract
    cJSON *extract = cJSON_GetObjectItemCaseSensitive(libraryJSON, "extract");
    if (cJSON_IsNull(extract)) {
        extract = NULL;
    }
    if (extract) { 
    cJSON *extract_local_map = NULL;
    if(!cJSON_IsObject(extract) && !cJSON_IsNull(extract))
    {
        goto end;//primitive map container
    }
    if(cJSON_IsObject(extract))
    {
        extractList = list_createList();
        keyValuePair_t *localMapKeyPair;
        cJSON_ArrayForEach(extract_local_map, extract)
        {
            cJSON *localMapObject = extract_local_map;
            list_addElement(extractList , localMapKeyPair);
        }
    }
    }

    // library->rules
    cJSON *rules = cJSON_GetObjectItemCaseSensitive(libraryJSON, "rules");
    if (cJSON_IsNull(rules)) {
        rules = NULL;
    }
    if (rules) { 
    cJSON *rules_local = NULL;
    if(!cJSON_IsArray(rules)) {
        goto end;//primitive container
    }
    rulesList = list_createList();

    cJSON_ArrayForEach(rules_local, rules)
    {
    }
    }


    if (name && !cJSON_IsNull(name)) name_local_str = strdup(name->valuestring);

    library_local_var = library_create_internal (
        name_local_str,
        downloads ? downloadsList : NULL,
        natives ? nativesList : NULL,
        extract ? extractList : NULL,
        rules ? rulesList : NULL
        );

    if (!library_local_var) {
        goto end;
    }

    return library_local_var;
end:
    if (name_local_str) {
        free(name_local_str);
        name_local_str = NULL;
    }
    if (downloadsList) {
        listEntry_t *listEntry = NULL;
        list_ForEach(listEntry, downloadsList) {
            keyValuePair_t *localKeyValue = listEntry->data;
            free(localKeyValue->key);
            localKeyValue->key = NULL;
            keyValuePair_free(localKeyValue);
            localKeyValue = NULL;
        }
        list_freeList(downloadsList);
        downloadsList = NULL;
    }
    if (nativesList) {
        listEntry_t *listEntry = NULL;
        list_ForEach(listEntry, nativesList) {
            keyValuePair_t *localKeyValue = listEntry->data;
            free(localKeyValue->key);
            localKeyValue->key = NULL;
            free(localKeyValue->value);
            localKeyValue->value = NULL;
            keyValuePair_free(localKeyValue);
            localKeyValue = NULL;
        }
        list_freeList(nativesList);
        nativesList = NULL;
    }
    if (extractList) {
        listEntry_t *listEntry = NULL;
        list_ForEach(listEntry, extractList) {
            keyValuePair_t *localKeyValue = listEntry->data;
            free(localKeyValue->key);
            localKeyValue->key = NULL;
            keyValuePair_free(localKeyValue);
            localKeyValue = NULL;
        }
        list_freeList(extractList);
        extractList = NULL;
    }
    if (rulesList) {
        list_freeList(rulesList);
        rulesList = NULL;
    }
    return NULL;

}
