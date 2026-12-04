#ifndef asset_index_TEST
#define asset_index_TEST

// the following is to include only the main from the first c file
#ifndef TEST_MAIN
#define TEST_MAIN
#define asset_index_MAIN
#endif // TEST_MAIN

#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include <stdbool.h>
#include "../external/cJSON.h"

#include "../model/asset_index.h"
asset_index_t* instantiate_asset_index(int include_optional);



asset_index_t* instantiate_asset_index(int include_optional) {
  asset_index_t* asset_index = NULL;
  if (include_optional) {
    asset_index = asset_index_create(
      "pre-1.6",
      "4759bad2824e419da9db32861fcdc3a274336532",
      73813,
      49381897,
      "https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json"
    );
  } else {
    asset_index = asset_index_create(
      "pre-1.6",
      "4759bad2824e419da9db32861fcdc3a274336532",
      73813,
      49381897,
      "https://launchermeta.mojang.com/v1/packages/4759bad2824e419da9db32861fcdc3a274336532/pre-1.6.json"
    );
  }

  return asset_index;
}


#ifdef asset_index_MAIN

void test_asset_index(int include_optional) {
    asset_index_t* asset_index_1 = instantiate_asset_index(include_optional);

	cJSON* jsonasset_index_1 = asset_index_convertToJSON(asset_index_1);
	printf("asset_index :\n%s\n", cJSON_Print(jsonasset_index_1));
	asset_index_t* asset_index_2 = asset_index_parseFromJSON(jsonasset_index_1);
	cJSON* jsonasset_index_2 = asset_index_convertToJSON(asset_index_2);
	printf("repeating asset_index:\n%s\n", cJSON_Print(jsonasset_index_2));
}

int main() {
  test_asset_index(1);
  test_asset_index(0);

  printf("Hello world \n");
  return 0;
}

#endif // asset_index_MAIN
#endif // asset_index_TEST
