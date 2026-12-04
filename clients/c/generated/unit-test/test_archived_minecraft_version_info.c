#ifndef archived_minecraft_version_info_TEST
#define archived_minecraft_version_info_TEST

// the following is to include only the main from the first c file
#ifndef TEST_MAIN
#define TEST_MAIN
#define archived_minecraft_version_info_MAIN
#endif // TEST_MAIN

#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include <stdbool.h>
#include "../external/cJSON.h"

#include "../model/archived_minecraft_version_info.h"
archived_minecraft_version_info_t* instantiate_archived_minecraft_version_info(int include_optional);



archived_minecraft_version_info_t* instantiate_archived_minecraft_version_info(int include_optional) {
  archived_minecraft_version_info_t* archived_minecraft_version_info = NULL;
  if (include_optional) {
    archived_minecraft_version_info = archived_minecraft_version_info_create(
      "b1.9-pre3",
      "snapshot",
      "2011-10-06",
      "2011-10-06",
      "pre-1.6",
      list_createList(),
      "net.minecraft.launchwrapper.Launch",
      "0",
      4,
      list_createList()
    );
  } else {
    archived_minecraft_version_info = archived_minecraft_version_info_create(
      "b1.9-pre3",
      "snapshot",
      "2011-10-06",
      "2011-10-06",
      "pre-1.6",
      list_createList(),
      "net.minecraft.launchwrapper.Launch",
      "0",
      4,
      list_createList()
    );
  }

  return archived_minecraft_version_info;
}


#ifdef archived_minecraft_version_info_MAIN

void test_archived_minecraft_version_info(int include_optional) {
    archived_minecraft_version_info_t* archived_minecraft_version_info_1 = instantiate_archived_minecraft_version_info(include_optional);

	cJSON* jsonarchived_minecraft_version_info_1 = archived_minecraft_version_info_convertToJSON(archived_minecraft_version_info_1);
	printf("archived_minecraft_version_info :\n%s\n", cJSON_Print(jsonarchived_minecraft_version_info_1));
	archived_minecraft_version_info_t* archived_minecraft_version_info_2 = archived_minecraft_version_info_parseFromJSON(jsonarchived_minecraft_version_info_1);
	cJSON* jsonarchived_minecraft_version_info_2 = archived_minecraft_version_info_convertToJSON(archived_minecraft_version_info_2);
	printf("repeating archived_minecraft_version_info:\n%s\n", cJSON_Print(jsonarchived_minecraft_version_info_2));
}

int main() {
  test_archived_minecraft_version_info(1);
  test_archived_minecraft_version_info(0);

  printf("Hello world \n");
  return 0;
}

#endif // archived_minecraft_version_info_MAIN
#endif // archived_minecraft_version_info_TEST
