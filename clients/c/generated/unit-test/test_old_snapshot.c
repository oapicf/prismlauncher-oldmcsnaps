#ifndef old_snapshot_TEST
#define old_snapshot_TEST

// the following is to include only the main from the first c file
#ifndef TEST_MAIN
#define TEST_MAIN
#define old_snapshot_MAIN
#endif // TEST_MAIN

#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include <stdbool.h>
#include "../external/cJSON.h"

#include "../model/old_snapshot.h"
old_snapshot_t* instantiate_old_snapshot(int include_optional);



old_snapshot_t* instantiate_old_snapshot(int include_optional) {
  old_snapshot_t* old_snapshot = NULL;
  if (include_optional) {
    old_snapshot = old_snapshot_create(
      "b1_9-pre3",
      "https://minecraft.wiki/w/Java_Edition_b1.9-pre3",
      "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json",
      "5b7fe76a602b7511c97740e36dc25040ccb6e76b",
      2087104,
      "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar"
    );
  } else {
    old_snapshot = old_snapshot_create(
      "b1_9-pre3",
      "https://minecraft.wiki/w/Java_Edition_b1.9-pre3",
      "https://archive.org/download/Minecraft-JSONs/b1.9-pre3.json",
      "5b7fe76a602b7511c97740e36dc25040ccb6e76b",
      2087104,
      "https://archive.org/download/assets.minecraft.net-2013-11-13/assets.minecraft.net/1_9-pre3/minecraft.jar"
    );
  }

  return old_snapshot;
}


#ifdef old_snapshot_MAIN

void test_old_snapshot(int include_optional) {
    old_snapshot_t* old_snapshot_1 = instantiate_old_snapshot(include_optional);

	cJSON* jsonold_snapshot_1 = old_snapshot_convertToJSON(old_snapshot_1);
	printf("old_snapshot :\n%s\n", cJSON_Print(jsonold_snapshot_1));
	old_snapshot_t* old_snapshot_2 = old_snapshot_parseFromJSON(jsonold_snapshot_1);
	cJSON* jsonold_snapshot_2 = old_snapshot_convertToJSON(old_snapshot_2);
	printf("repeating old_snapshot:\n%s\n", cJSON_Print(jsonold_snapshot_2));
}

int main() {
  test_old_snapshot(1);
  test_old_snapshot(0);

  printf("Hello world \n");
  return 0;
}

#endif // old_snapshot_MAIN
#endif // old_snapshot_TEST
