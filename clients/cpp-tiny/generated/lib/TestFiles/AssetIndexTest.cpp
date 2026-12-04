
#include "AssetIndex.h"

using namespace Tiny;

#include <string>
#include <list>
#include <unity.h>
#include "bourne/json.hpp"



void test_AssetIndex_id_is_assigned_from_json()
{


    bourne::json input =
    {
        "id", "hello"
    };

    AssetIndex obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getId().c_str());






}


void test_AssetIndex_sha1_is_assigned_from_json()
{


    bourne::json input =
    {
        "sha1", "hello"
    };

    AssetIndex obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getSha1().c_str());






}


void test_AssetIndex_size_is_assigned_from_json()
{






    bourne::json input =
    {
        "size", 1
    };

    AssetIndex obj(input.dump());

    TEST_ASSERT_EQUAL_INT(1, obj.getSize());


}


void test_AssetIndex_totalSize_is_assigned_from_json()
{






    bourne::json input =
    {
        "totalSize", 1
    };

    AssetIndex obj(input.dump());

    TEST_ASSERT_EQUAL_INT(1, obj.getTotalSize());


}


void test_AssetIndex_url_is_assigned_from_json()
{


    bourne::json input =
    {
        "url", "hello"
    };

    AssetIndex obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getUrl().c_str());






}



void test_AssetIndex_id_is_converted_to_json()
{

    bourne::json input =
    {
        "id", "hello"
    };

    AssetIndex obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["id"] == output["id"]);



}


void test_AssetIndex_sha1_is_converted_to_json()
{

    bourne::json input =
    {
        "sha1", "hello"
    };

    AssetIndex obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["sha1"] == output["sha1"]);



}


void test_AssetIndex_size_is_converted_to_json()
{



    bourne::json input =
    {
        "size", 1
    };

    AssetIndex obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["size"] == output["size"]);

}


void test_AssetIndex_totalSize_is_converted_to_json()
{



    bourne::json input =
    {
        "totalSize", 1
    };

    AssetIndex obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["totalSize"] == output["totalSize"]);

}


void test_AssetIndex_url_is_converted_to_json()
{

    bourne::json input =
    {
        "url", "hello"
    };

    AssetIndex obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["url"] == output["url"]);



}


