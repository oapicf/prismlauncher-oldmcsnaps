
#include "OldSnapshot.h"

using namespace Tiny;

#include <string>
#include <list>
#include <unity.h>
#include "bourne/json.hpp"



void test_OldSnapshot_id_is_assigned_from_json()
{


    bourne::json input =
    {
        "id", "hello"
    };

    OldSnapshot obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getId().c_str());






}


void test_OldSnapshot_wiki_is_assigned_from_json()
{


    bourne::json input =
    {
        "wiki", "hello"
    };

    OldSnapshot obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getWiki().c_str());






}


void test_OldSnapshot_url_is_assigned_from_json()
{


    bourne::json input =
    {
        "url", "hello"
    };

    OldSnapshot obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getUrl().c_str());






}


void test_OldSnapshot_sha1_is_assigned_from_json()
{


    bourne::json input =
    {
        "sha1", "hello"
    };

    OldSnapshot obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getSha1().c_str());






}


void test_OldSnapshot_size_is_assigned_from_json()
{






    bourne::json input =
    {
        "size", 1
    };

    OldSnapshot obj(input.dump());

    TEST_ASSERT_EQUAL_INT(1, obj.getSize());


}


void test_OldSnapshot_jar_is_assigned_from_json()
{


    bourne::json input =
    {
        "jar", "hello"
    };

    OldSnapshot obj(input.dump());

    TEST_ASSERT_EQUAL_STRING("hello", obj.getJar().c_str());






}



void test_OldSnapshot_id_is_converted_to_json()
{

    bourne::json input =
    {
        "id", "hello"
    };

    OldSnapshot obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["id"] == output["id"]);



}


void test_OldSnapshot_wiki_is_converted_to_json()
{

    bourne::json input =
    {
        "wiki", "hello"
    };

    OldSnapshot obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["wiki"] == output["wiki"]);



}


void test_OldSnapshot_url_is_converted_to_json()
{

    bourne::json input =
    {
        "url", "hello"
    };

    OldSnapshot obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["url"] == output["url"]);



}


void test_OldSnapshot_sha1_is_converted_to_json()
{

    bourne::json input =
    {
        "sha1", "hello"
    };

    OldSnapshot obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["sha1"] == output["sha1"]);



}


void test_OldSnapshot_size_is_converted_to_json()
{



    bourne::json input =
    {
        "size", 1
    };

    OldSnapshot obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["size"] == output["size"]);

}


void test_OldSnapshot_jar_is_converted_to_json()
{

    bourne::json input =
    {
        "jar", "hello"
    };

    OldSnapshot obj(input.dump());

    bourne::json output = bourne::json::object();

    output = obj.toJson();

    TEST_ASSERT(input["jar"] == output["jar"]);



}


