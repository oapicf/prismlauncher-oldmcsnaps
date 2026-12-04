#ifndef library_TEST
#define library_TEST

// the following is to include only the main from the first c file
#ifndef TEST_MAIN
#define TEST_MAIN
#define library_MAIN
#endif // TEST_MAIN

#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include <stdbool.h>
#include "../external/cJSON.h"

#include "../model/library.h"
library_t* instantiate_library(int include_optional);



library_t* instantiate_library(int include_optional) {
  library_t* library = NULL;
  if (include_optional) {
    library = library_create(
      "net.minecraft:launchwrapper:1.5",
      list_createList(),
      list_createList(),
      list_createList(),
      list_createList()
    );
  } else {
    library = library_create(
      "net.minecraft:launchwrapper:1.5",
      list_createList(),
      list_createList(),
      list_createList(),
      list_createList()
    );
  }

  return library;
}


#ifdef library_MAIN

void test_library(int include_optional) {
    library_t* library_1 = instantiate_library(include_optional);

	cJSON* jsonlibrary_1 = library_convertToJSON(library_1);
	printf("library :\n%s\n", cJSON_Print(jsonlibrary_1));
	library_t* library_2 = library_parseFromJSON(jsonlibrary_1);
	cJSON* jsonlibrary_2 = library_convertToJSON(library_2);
	printf("repeating library:\n%s\n", cJSON_Print(jsonlibrary_2));
}

int main() {
  test_library(1);
  test_library(0);

  printf("Hello world \n");
  return 0;
}

#endif // library_MAIN
#endif // library_TEST
