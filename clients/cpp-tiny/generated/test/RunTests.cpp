
#include "ArchivedMinecraftVersionInfoTest.cpp"

#include "AssetIndexTest.cpp"

#include "LibraryTest.cpp"

#include "OldSnapshotTest.cpp"

#include "OldSnapshotsManifestTest.cpp"



void setUp(){}

void tearDown(){}

void runTests(){
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_id_is_assigned_from_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_type_is_assigned_from_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_time_is_assigned_from_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_releaseTime_is_assigned_from_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_assets_is_assigned_from_json);
    
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_mainClass_is_assigned_from_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_minecraftArguments_is_assigned_from_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_minimumLauncherVersion_is_assigned_from_json);
    
    
    
    
    RUN_TEST(test_AssetIndex_id_is_assigned_from_json);
    
    
    RUN_TEST(test_AssetIndex_sha1_is_assigned_from_json);
    
    
    RUN_TEST(test_AssetIndex_size_is_assigned_from_json);
    
    
    RUN_TEST(test_AssetIndex_totalSize_is_assigned_from_json);
    
    
    RUN_TEST(test_AssetIndex_url_is_assigned_from_json);
    
    
    
    RUN_TEST(test_Library_name_is_assigned_from_json);
    
    
    
    RUN_TEST(test_Library_natives_is_assigned_from_json);
    
    
    
    
    
    RUN_TEST(test_OldSnapshot_id_is_assigned_from_json);
    
    
    RUN_TEST(test_OldSnapshot_wiki_is_assigned_from_json);
    
    
    RUN_TEST(test_OldSnapshot_url_is_assigned_from_json);
    
    
    RUN_TEST(test_OldSnapshot_sha1_is_assigned_from_json);
    
    
    RUN_TEST(test_OldSnapshot_size_is_assigned_from_json);
    
    
    RUN_TEST(test_OldSnapshot_jar_is_assigned_from_json);
    
    
    
    

    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_id_is_converted_to_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_type_is_converted_to_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_time_is_converted_to_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_releaseTime_is_converted_to_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_assets_is_converted_to_json);
    
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_mainClass_is_converted_to_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_minecraftArguments_is_converted_to_json);
    
    
    RUN_TEST(test_ArchivedMinecraftVersionInfo_minimumLauncherVersion_is_converted_to_json);
    
    
    
    
    RUN_TEST(test_AssetIndex_id_is_converted_to_json);
    
    
    RUN_TEST(test_AssetIndex_sha1_is_converted_to_json);
    
    
    RUN_TEST(test_AssetIndex_size_is_converted_to_json);
    
    
    RUN_TEST(test_AssetIndex_totalSize_is_converted_to_json);
    
    
    RUN_TEST(test_AssetIndex_url_is_converted_to_json);
    
    
    
    RUN_TEST(test_Library_name_is_converted_to_json);
    
    
    
    RUN_TEST(test_Library_natives_is_converted_to_json);
    
    
    
    
    
    RUN_TEST(test_OldSnapshot_id_is_converted_to_json);
    
    
    RUN_TEST(test_OldSnapshot_wiki_is_converted_to_json);
    
    
    RUN_TEST(test_OldSnapshot_url_is_converted_to_json);
    
    
    RUN_TEST(test_OldSnapshot_sha1_is_converted_to_json);
    
    
    RUN_TEST(test_OldSnapshot_size_is_converted_to_json);
    
    
    RUN_TEST(test_OldSnapshot_jar_is_converted_to_json);
    
    
    
    


}

int main(void) {
    UNITY_BEGIN();
    runTests();
    return UNITY_END();
}

void setup() {
    UNITY_BEGIN();
    runTests();
    UNITY_END();
}

void loop() {

}
