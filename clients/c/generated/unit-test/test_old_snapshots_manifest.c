#ifndef old_snapshots_manifest_TEST
#define old_snapshots_manifest_TEST

// the following is to include only the main from the first c file
#ifndef TEST_MAIN
#define TEST_MAIN
#define old_snapshots_manifest_MAIN
#endif // TEST_MAIN

#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include <stdbool.h>
#include "../external/cJSON.h"

#include "../model/old_snapshots_manifest.h"
old_snapshots_manifest_t* instantiate_old_snapshots_manifest(int include_optional);



old_snapshots_manifest_t* instantiate_old_snapshots_manifest(int include_optional) {
  old_snapshots_manifest_t* old_snapshots_manifest = NULL;
  if (include_optional) {
    old_snapshots_manifest = old_snapshots_manifest_create(
      list_createList()
    );
  } else {
    old_snapshots_manifest = old_snapshots_manifest_create(
      list_createList()
    );
  }

  return old_snapshots_manifest;
}


#ifdef old_snapshots_manifest_MAIN

void test_old_snapshots_manifest(int include_optional) {
    old_snapshots_manifest_t* old_snapshots_manifest_1 = instantiate_old_snapshots_manifest(include_optional);

	cJSON* jsonold_snapshots_manifest_1 = old_snapshots_manifest_convertToJSON(old_snapshots_manifest_1);
	printf("old_snapshots_manifest :\n%s\n", cJSON_Print(jsonold_snapshots_manifest_1));
	old_snapshots_manifest_t* old_snapshots_manifest_2 = old_snapshots_manifest_parseFromJSON(jsonold_snapshots_manifest_1);
	cJSON* jsonold_snapshots_manifest_2 = old_snapshots_manifest_convertToJSON(old_snapshots_manifest_2);
	printf("repeating old_snapshots_manifest:\n%s\n", cJSON_Print(jsonold_snapshots_manifest_2));
}

int main() {
  test_old_snapshots_manifest(1);
  test_old_snapshots_manifest(0);

  printf("Hello world \n");
  return 0;
}

#endif // old_snapshots_manifest_MAIN
#endif // old_snapshots_manifest_TEST
